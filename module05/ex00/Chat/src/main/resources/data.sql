insert into chat.users (login, password) VALUES ('alvares', '123456789');
insert into chat.users (login, password) VALUES ('alvares1', '1234567891');
insert into chat.users (login, password) VALUES ('alvares2', '1234567892');
insert into chat.users (login, password) VALUES ('alvares3', '1234567893');
insert into chat.users (login, password) VALUES ('alvares4', '1234567894');
insert into chat.users (login, password) VALUES ('alvares5', '1234567895');

insert into chat.rooms (owner, chat_name) VALUES (1, 'room1');
insert into chat.rooms (owner, chat_name) VALUES (2, 'room2');
insert into chat.rooms (owner, chat_name) VALUES (3, 'room3');
insert into chat.rooms (owner, chat_name) VALUES (4, 'room4');
insert into chat.rooms (owner, chat_name) VALUES (5, 'room5');

insert into chat.messages (author, room, message, send_date) VALUES (1, 2, 'here is message from user 1 to room 2', current_timestamp);
insert into chat.messages (author, room, message, send_date) VALUES (1, 2, 'here is message from user 1 to room 2', current_timestamp);
insert into chat.messages (author, room, message, send_date) VALUES (2, 3, 'here is message from user 2 to room 3', current_timestamp);
insert into chat.messages (author, room, message, send_date) VALUES (3, 4, 'here is message from user 3 to room 4', current_timestamp);
insert into chat.messages (author, room, message, send_date) VALUES (1, 5, 'here is message from user 1 to room 5', current_timestamp);
insert into chat.messages (author, room, message, send_date) VALUES (5, 2, 'here is message from user 5 to room 2', current_timestamp);