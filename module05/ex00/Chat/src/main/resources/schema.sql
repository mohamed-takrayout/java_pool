create schema if not exists chat;

drop table if exists chat.users, chat.rooms, chat.messages;


create table if not exists chat.users (
    id          bigserial primary key ,
    login       text not null ,
    password    varchar
);

create table if not exists chat.rooms (
    id        bigserial primary key ,
    owner       bigint not null references chat.users(id),
    name   text not null
);

create table if not exists chat.messages (
    id          bigserial primary key,
    author      bigint not null references chat.users(id),
    room        bigint not null references chat.rooms(id),
    message     text not null ,
    date   timestamp
);