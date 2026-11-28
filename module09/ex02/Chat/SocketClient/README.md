# Socket Chat Client

This project contains the terminal client for the Ex02 socket chat. It connects
to the server, exchanges JSON Lines over TCP, and presents sign-in, signup,
room, and chat menus.

For the server-side explanation, see [`../SocketServer/README.md`](../SocketServer/README.md).
The shared protocol and PostgreSQL setup are in [`../README.md`](../README.md).

## Starting point

`fr._42.sockets.app.Main` expects exactly one argument in the form
`--server-port=8081`. The current client connects to `127.0.0.1` at that port;
there is no host argument, so the server must be reachable on the same
machine's loopback interface.

Build and run:

```sh
mvn package
java -jar target/socket-client.jar --server-port=8081
```

Start the server first, using the instructions in
[`../SocketServer/README.md`](../SocketServer/README.md).

## Socket fundamentals used here

### Connecting to a listening server

The client creates a Java `Socket` with `127.0.0.1` and the selected port.
Creating it requests a TCP connection to the server's listening `ServerSocket`.
If the server is not listening or the connection cannot be established, the
constructor fails with an `IOException`, which is reported as a connection
failure.

Once connected, the socket provides an input stream and an output stream. They
are separate directions: the client writes requests to the server and reads
responses/events from it. TCP is full-duplex and preserves byte order, but is
only a byte stream; it does not mark where an application message starts or
ends.

### UTF-8 and JSON Lines framing

The client wraps the socket streams with UTF-8 readers/writers. Requests are
serialized by Jackson into JSON text, followed by a newline, then flushed.
Responses are read as newline-delimited text and parsed into JSON nodes.
This newline is important: it frames one complete JSON object on top of TCP's
unframed byte stream. One request or response is therefore one JSON object per
line.

`send()` serializes and writes a request. `sendAndRead()` sends a request and
waits for the next response. The protocol is not binary and does not use a
separate message-length header.

### Background receiver and response queue

The client starts one daemon thread named `chat-server-listener`. That thread
is the only code that reads directly from the socket. It continuously calls
`readLine()`, parses each incoming JSON object, and puts it into a
`LinkedBlockingQueue`.

Other client code calls `readResponse()`, which blocks on `responses.take()`
until an object is available. This design separates socket reading from user
interaction:

- The receiver can notice a server shutdown even while the user is looking at
  a menu prompt and has not sent a request.
- Menu code can wait for the next command response without reading the socket
  itself.
- During room chat, a listener consumes queued events and prints incoming chat
  messages while the main thread waits for keyboard input.

The queue is a thread-safe handoff between the socket-reading thread and the
code that handles responses. It is not a second network connection; all
messages still travel over the same TCP socket.

If a `SERVER_STOPPED` event arrives, the receiver prints its message and exits
the client process. If the socket closes unexpectedly without a shutdown
event, it reports that the server stopped or the connection was lost and exits.
When the user sends `EXIT`, the client marks itself as intentionally closing
so the receiver does not treat the expected connection close as an error.

## Client flow

### Connection and greeting

`Client.start()` uses try-with-resources for the socket, its UTF-8 streams, and
the console `Scanner`. These resources are closed when the client finishes.
After starting the receiver thread, the client waits for the first queued
response, which is the server's `GREETING`, and displays its message.

### Authentication menu

The authentication menu lets the user sign in, sign up, or exit:

- `SIGN_UP` sends the entered username and password. The server trims both
  values and hashes the password before saving it.
- `SIGN_IN` sends the credentials. On `AUTHENTICATED`, the client remembers
  the returned user ID and enters the room menu. The response may already
  include a restored room and its history.
- `EXIT` asks the server to close the session.

The client does not connect directly to PostgreSQL. All account access and
password checking happen on the server.

### Room menu and chat

The room menu can create a room, list rooms and join one, or exit. A successful
create/join response includes the room ID, room name, and recent history. The
client prints the history before starting its room event loop.

While in a room, the client sends `SEND_MESSAGE` requests for non-empty text.
Typing `Exit` sends `LEAVE_ROOM`; the client waits for `ROOM_LEFT` and returns
to the room menu. Incoming `CHAT_MESSAGE` events are printed with the sender's
name and message. The server is responsible for persistence and delivery to
the room's current members.

## Protocol overview

Each request is one JSON object with a `command`, for example:

```json
{"command":"SIGN_IN","username":"alex","password":"example"}
```

The server replies with JSON objects containing a `type` and usually a
human-readable `message`. It can also send events that are not direct replies:

- `CHAT_MESSAGE`: a room message broadcast.
- `SERVER_STOPPED`: normal server shutdown notification.

The complete command list and payload fields are documented in the shared
[`../README.md`](../README.md).

## Network and security notes

The current client hard-codes the server host to `127.0.0.1`, which is the
loopback address for the same machine. TCP by itself provides reliable
delivery, not encryption or application authentication. The client sends
credentials as ordinary JSON over the connection; the server hashes passwords
before database storage, but that does not encrypt credentials while they are
in transit. Do not expose this protocol on an untrusted network without adding
TLS.
