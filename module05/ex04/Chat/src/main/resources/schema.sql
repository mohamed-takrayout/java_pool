create schema if not exists chat;

drop table if exists users, rooms, messages;


create table if not exists users (
    id          bigserial primary key ,
    login       text not null ,
    password    varchar
);

create table if not exists rooms (
    id        bigserial primary key ,
    owner       bigint not null references users(id),
    name   text not null
);

create table if not exists messages (
    id          bigserial primary key,
    author      bigint not null references users(id),
    room        bigint not null references rooms(id),
    message     text not null ,
    date   timestamp
);