create database Campesena;
use Campesena;

create table animal(
	codigo int auto_increment,
    categoria varchar(60) not null,
    raza varchar(60) not null,
    color varchar(60) not null,
    tamaño decimal not null,
    genero enum("Masculino","Femenino") not null,
    nombre varchar(255) not null,
    primary key (codigo)    
);


create table rol(
	id int auto_increment,
    tipo varchar(50) not null,
    primary key (id)    
);

create table usuario(
	identificacion varchar(10) not null,
    id_rol int not null,
    tipo_identificacion varchar(100) not null,
    nombre varchar(80) not null,
    direccion varchar(100) not null,
	telefono varchar(15),
    password varchar(10),
    primary key (identificacion),
	foreign key (id_rol) references rol (id)
);


create table historial_clinico(
	codigo varchar(8) not null,
    codigo_animal int not null,
    identificacion_usuario varchar(10) not null,
    diagnostico text not null,
	tratamiento varchar(255) not null,
    medicamentos text not null,
    fecha_visita date not null,
    observaciones text,
    primary key (codigo),
    foreign key (codigo_animal) references animal (codigo),
    foreign key (identificacion_usuario) references usuario (identificacion)
);

insert into rol (tipo) values
('Administrador'),('capataz');
select * from rol;
