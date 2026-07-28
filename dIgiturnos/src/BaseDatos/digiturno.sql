create database digiturno;
use digiturno;


create table visitante (
    docvidi varchar(11)not null,
    nomVisi varchar(30) not null,
    apreVisi varchar(30) not null,
    telvisi varchar(10) not null,
    emaVisi  varchar(100) not null,
    primary key ( docvidi )
);
 create table ingreso (
    codIng int auto_increment not null,
    docVisiIng varchar(11) not null,
    fecIng datetime not null,
    depeIng varchar(20) not null,
    motIng varchar(20) not null,
    primary key (codIng),
    foreign key (docVisiIng) references visitante(docvidi)
    );
