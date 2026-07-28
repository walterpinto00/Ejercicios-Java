create database Colegio;
use colegio;

create table estudiante(
docEst varchar(11) not null,
nomEst varchar(30) not null,
apeEst varchar(30) not null,
dirEst varchar (60) not null,
telEst varchar(11) not null,
primary key (docEst)
);

create table acudiente(
docAcu varchar(11) not null,
nomAcu varchar(30) not null,
apeAcu varchar(30) not null,
dirAcu varchar(60) not null,
telAcu varchar(11) not null,
emaAcu varchar(30) not null,
primary key (docAcu)
);

create  table profesor(
docPro varchar(11) not null,
nomPro varchar(30) not null,
apePro varchar(30) not null,
dirPro varchar(60) not null,
telPro varchar(11) not null,
emaPro varchar(30) not null,
titPro varchar (30) not null,
primary key (docPro)
);

create table materia(
codMat int not null auto_increment,
nomMat varchar(30)  not null,
graMat varchar(10)  not null,
primary key (codMat)
);


create table acudientexestudiante(
consAcuxEst int not null auto_increment,
docAcuAcuxEst varchar(11) not null,
docEstAcuxEst varchar(11) not null,
primary key (consAcuxEst),
foreign key  (docAcuAcuxEst) references acudiente(docAcu),
foreign key (docEstAcuxEst) references estudiante(docEst)
);

create table materiaxprofesor(
conMatxPro int not null auto_increment,
codMatMatxPro integer not null,
docProfMatxPro varchar(11) not null,
graMatxPro varchar(10) not null,
primary key (conMatxPro),
foreign key (codMatMatxPro) references materia (codMat),
foreign key(docProfMatxPro) references profesor(docPro)
);

#Registros


insert into estudiante
(docEst, nomEst, apeEst, dirEst, telEst)
values
('1098001', 'walter fabian', 'pinto', 'vereda cacaos', '3150000001'),
('1098002', 'ana maria', 'gomez', 'bucaramanga centro', '3100000002');

select * from estudiante;


insert into acudiente
(docAcu, nomAcu, apeAcu, dirAcu, telAcu, emaAcu)
values
('6350001', 'carlos', 'pinto', 'vereda cacaos', '3200000001', 'carlos@mail.com'),
('6350002', 'elena', 'rodriguez', 'floridablanca', '3180000002', 'elena@mail.com');

select * from acudiente;


insert into profesor
(docPro, nomPro, apePro, dirPro, telPro, emaPro, titPro)
values
('9120001', 'jorge', 'luis', 'giron', '3110000001', 'jorge@colegio.edu', 'profesional'),
('9120002', 'martha', 'casas', 'piedecuesta', '3120000002', 'martha@colegio.edu', 'magister');

select * from profesor;


insert into materia
(nomMat, graMat)
values
('matematicas', 'primero'),
('español', 'segundo');

select * from materia;


insert into acudientexestudiante
(docAcuAcuxEst, docEstAcuxEst)
values
('6350001', '1098001'),
('6350002', '1098002');

select * from acudientexestudiante;


insert into materiaxprofesor
(codMatMatxPro, docProfMatxPro, graMatxPro)
values
(1, '9120001', 'primero'),
(2, '9120002', 'segundo');

select * from materiaxprofesor;


