# Socket Chat Server

This project contains the server for the Ex02 socket chat. It accepts TCP
connections, authenticates users, handles room commands, persists messages, and
sends room events to connected clients.

For the client-side explanation and launch steps, see
[`../SocketClient/README.md`](../SocketClient/README.md). The shared protocol
and database setup are described in [`../README.md`](../README.md).

## Starting point

`fr._42.sockets.app.Main` reads one argument in the form
`--port=8081`, parses the port, and creates a `Server`. The server port is the
local TCP port clients must connect to. The sample client connects to
`127.0.0.1`, so by default client and server are expected to run on the same
machine.

Build and run:

```sh
mvn package
java -jar target/socket-server.jar --port=8081
```

The server loads PostgreSQL settings from `src/main/resources/db.properties`.
That file must contain `db.url`, `db.user`, `db.password`, and
`db.driver.name` values for the database described in the main project README.

## Socket fundamentals used here

### TCP connection and ports

TCP is a reliable, ordered, two-way byte stream between two endpoints. The
server endpoint is identified by its IP address and port; the client endpoint
also has an address and a temporary local port. TCP preserves byte order, but
it does **not** preserve application-level message boundaries. A call to
`read()` is not guaranteed to return one complete message, and two writes may
arrive together.

The server creates a `ServerSocket` on the configured port. Binding reserves
that port for listening. The call to `accept()` blocks until a client requests
a connection. When one arrives, `accept()` returns a separate connected
`Socket`. The listening `ServerSocket` continues accepting other clients; each
accepted `Socket` represents a different conversation. Closing the listening
socket stops new connections, while closing a connected socket ends that
client's connection.

### Turning the byte stream into messages

The server gets the connected socket's input and output streams and wraps them
in character streams using UTF-8:

1. `InputStreamReader` decodes incoming bytes as UTF-8.
2. `BufferedReader` buffers the decoded characters and `readLine()` waits for a
   newline.
3. `OutputStreamWriter` encodes outgoing characters as UTF-8.
4. `BufferedWriter` buffers text; `newLine()` marks the end of one response,
   and `flush()` makes buffered bytes available to the client.

The newline is the protocol's **message delimiter**. Each line contains one
complete JSON object. This is called JSON Lines (or newline-delimited JSON).
The receiver reads a full line before asking Jackson to parse the JSON. Both
ends must use the same framing rule; without it, a receiver would not know
where one JSON object ends in TCP's continuous stream.

The server's `writeJson` method is synchronized. Multiple server activities
can send to the same client (for example, a command response and a room
broadcast), so synchronization prevents two threads from interleaving their
characters in the same output stream.

### Connection thread and request lifecycle

`Server.start()` accepts connections in a loop. For every accepted socket it
creates a `ClientHandler`, registers it, and starts a dedicated Java thread.
`ClientHandler` implements `Runnable`; its `run()` method owns that connection's
request loop. Because `accept()` and `readLine()` are blocking operations, a
thread can wait for one client without stopping the server from accepting or
serving other clients.

Each handler:

1. Sends a `GREETING` JSON response.
2. Reads and handles authentication requests until the user signs in or the
   connection closes.
3. Reads authenticated commands until `EXIT`, a disconnect, or shutdown.
4. Removes itself from the room and connection registries and closes its
   socket in `finally`.

The code uses concurrent sets/maps because the accept thread, client-handler
threads, and shutdown hook can access connection state at the same time.
`roomClients` maps a room ID to the set of connected handlers currently in that
room. The separate `clients` set includes every connection, including clients
who have not signed in or joined a room.

### Sending and receiving are independent directions

A TCP socket is full-duplex: client and server can send bytes independently in
both directions while the connection is open. The server reads requests from
the socket's input stream and writes responses/events to its output stream.
Responses are not limited to one per request: room chat messages are
unsolicited broadcasts, and shutdown is sent as a `SERVER_STOPPED` event.

TCP does not encrypt data. This application uses plain TCP and UTF-8 JSON, so
credentials and messages are not protected from network observers. Use a
trusted network or add TLS before exposing it to untrusted networks.

## Server components

### `Server`

`Server` owns the listening socket, the Spring application context, the
repositories/services, and concurrent client registries. `broadcast(roomId,
event)` looks up the current handlers for a room and writes the event to each.
A failed write is logged and that handler is removed from the room registry.

When the server is stopped normally, a JVM shutdown hook calls `stop()`.
Shutdown is guarded so it runs once. It marks the server as stopping, snapshots
the connected clients, sends each a `SERVER_STOPPED` event, clears room
registries, and closes the listening socket. Closing the listening socket
unblocks `accept()`. The application context is closed when `start()` exits.
Forced termination (for example, `kill -9` or power loss) does not run JVM
shutdown hooks and cannot guarantee a final notification.

### `ClientHandler`

Each handler contains exactly one accepted client socket and its reader and
writer. It parses request JSON into Jackson `JsonNode` objects and builds
responses using `ObjectNode`/`ArrayNode`. It is also responsible for checking
command values, validating fields, authenticating the user, and maintaining
that connection's current room.

The handler uses the authenticated account ID as the sender when persisting a
message; a client-provided `fromId` is not trusted for message ownership.
`SEND_MESSAGE` must identify the room the handler is currently in. After the
message is saved, the handler broadcasts a `CHAT_MESSAGE` to that room's
connected clients.

Duplicate usernames and room names are reported as user-friendly errors when
the database raises Spring's `DuplicateKeyException`. The database's
`UNIQUE` constraints are the final authority and also prevent duplicates from
concurrent signup/room-creation requests.

## Persistence and Spring wiring

`SocketsApplicationConfig` loads `db.properties`, creates a HikariCP connection
pool as a Spring `DataSource`, and provides a BCrypt password encoder.
Component scanning constructs the repositories and user service. `Server`
retrieves these components from the Spring context instead of constructing
database dependencies itself.

- `UsersServiceImpl` hashes passwords with BCrypt on signup and verifies
  passwords with `matches` on sign-in. The database stores the hash, not the
  original password.
- `UsersRepositoryImpl` reads and writes accounts through Spring JDBC.
- `RoomsRepositoryImpl` reads/writes rooms and maintains auxiliary
  `room_users` and `user_last_room` tables. A user's most recently visited room
  is restored after sign-in.
- `MessagesRepositoryImpl` saves messages and loads the latest 30 messages for
  a room. It fetches newest-first with SQL `LIMIT`, then reverses the results
  for chronological display.
- `User`, `Room`, and `Message` are data models used to move database values
  between repository, service, and handler code. They are not themselves
  database connections or socket messages; the handler explicitly maps them
  to/from JSON fields.
- `CrudRepository<T>` describes the common find/save/update/delete operations
  used by repositories. `UsersRepository` adds a lookup by username.

At startup, `RoomsRepositoryImpl` creates the auxiliary room tables and the
message-history index if absent. The base `users`, `rooms`, and `messages`
tables must already exist; see the shared README for their exact PostgreSQL
schema.

## Concurrency terms in this implementation

- `ConcurrentHashMap.newKeySet()` allows handlers to be added and removed while
  broadcasts or shutdown enumerate clients.
- `ConcurrentMap.compute` updates room membership for a room atomically, so
  simultaneous joins/leaves do not overwrite a set update.
- `synchronized` on `writeJson` lets only one thread write a given handler's
  response at a time.
- `volatile` on the current room ID makes room changes visible to the handler
  cleanup path and other threads that inspect it.
- The shutdown lock and `AtomicBoolean` make shutdown one-time and prevent a
  connection from being registered after shutdown has started.
