
CREATE DATABASE citas;
USE citas;

CREATE TABLE profesional (
    docProf VARCHAR(11) NOT NULL,
    nomProf VARCHAR(30) NOT NULL,
    apeProf VARCHAR(30) NOT NULL,
    emaProf VARCHAR(100) NOT NULL,
    TarProf VARCHAR(10) NOT NULL,
    RolProf VARCHAR(20) NOT NULL,
    telProf VARCHAR(11) NOT NULL,
    PRIMARY KEY (docProf)
);

CREATE TABLE grupo (
    codGrupo VARCHAR(10) NOT NULL,
    nomGrupo VARCHAR(300) NOT NULL,
    fechainiGrupo DATE NOT NULL,
    fechafinGrupo DATE NOT NULL,
    ambGrupo VARCHAR(10),
    inslidGrupo VARCHAR(200),
    jornGrupo VARCHAR(10),
    PRIMARY KEY (codGrupo)
);

CREATE TABLE aprendiz (
    docApre VARCHAR(11) NOT NULL,
    codGrupo VARCHAR(10),
    nomApre VARCHAR(30) NOT NULL,
    apeApre VARCHAR(30) NOT NULL,
    emaApre VARCHAR(100),
    epsApre VARCHAR(50),
    telapre VARCHAR(11),
    conemerapre VARCHAR(100),
    telconemerapre VARCHAR(11),
    PRIMARY KEY (docApre),
    FOREIGN KEY (codGrupo) REFERENCES grupo (codGrupo)
);

CREATE TABLE agendamiento (
    codAg INT AUTO_INCREMENT NOT NULL,
    docApre VARCHAR(11) NOT NULL,
    docprof VARCHAR(11) NOT NULL,
    fechaAg VARCHAR(10),
    horaAg VARCHAR(7),
    motagenAg VARCHAR(300),
    PRIMARY KEY (codAg),
    FOREIGN KEY (docApre) REFERENCES aprendiz (docApre),
    FOREIGN KEY (docprof) REFERENCES profesional (docProf)
);

CREATE TABLE historiaclinica (
    codHst INT AUTO_INCREMENT NOT NULL,
    codAg INT NOT NULL,
    docapreHst VARCHAR(11) NOT NULL,
    desccitaHst VARCHAR(300),
    obsercitaHst VARCHAR(300),
    medicamentosHst TEXT,
    PRIMARY KEY (codHst),
    FOREIGN KEY (codAg) REFERENCES agendamiento (codAg),
    FOREIGN KEY (docapreHst) REFERENCES aprendiz (docApre)
);

INSERT INTO profesional (docProf, nomProf, apeProf, emaProf, TarProf, RolProf, telProf) 
VALUES 
('112233', 'Ana Maria', 'Suarez', 'ana@mail.com', 'TP-50', 'Psicologa', '3001'),
('445566', 'Jorge Ivan', 'Perez', 'jorge@mail.com', 'TP-80', 'Enfermero', '3152');

INSERT INTO grupo (codGrupo, nomGrupo, fechainiGrupo, fechafinGrupo, ambGrupo, inslidGrupo, jornGrupo) 
VALUES 
('g01', 'ADSO', '2026-01-20', '2027-12-15', 'Amb-102', 'Carlos Rodriguez', 'Mañana'),
('g02', 'Gestion', '2026-02-10', '2027-11-20', 'Amb-205', 'Marta Lopez', 'Tarde');

INSERT INTO aprendiz (docApre, codGrupo, nomApre, apeApre, emaApre, epsApre, telapre, conemerapre, telconemerapre) 
VALUES 
('101010', 'g01', 'Juan Esteban', 'Garcia', 'juan@mail.com', 'Sura', '300400', 'Elena', '310222'),
('202020', 'g02', 'Luisa Fernanda', 'Mora', 'luisa@mail.com', 'Sanitas', '311700', 'Luis', '320555');

INSERT INTO agendamiento (docApre, docprof, fechaAg, horaAg, motagenAg) 
VALUES 
('101010', '112233', '15-04-2026', '08:30', 'Orientacion'),
('202020', '445566', '16-04-2026', '14:00', 'Salud');

INSERT INTO historiaclinica (codAg, docapreHst, desccitaHst, obsercitaHst, medicamentosHst) 
VALUES 
(1, '101010', 'Buen estado', 'Seguimiento', 'Ninguno'),
(2, '202020', 'Control', 'Estable', 'Vitaminas');

SELECT * FROM profesional;
SELECT * FROM grupo;
SELECT * FROM aprendiz;
SELECT * FROM agendamiento;
SELECT * FROM historiaclinica;