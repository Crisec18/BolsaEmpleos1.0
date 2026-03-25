Drop database if exists base_bolsa_empleo;
create database if not exists base_bolsa_empleo;
use base_bolsa_empleo;

--  Tabla Base
create table usuario(
	idUsuario int primary key auto_increment,
	correo varchar(100) not null unique,
    clave varchar(100) not null,
    estadoAprobacion bool default false
);
--  Tablas Hijas (Usan el ID del usuario) y siguiendo el uml
create table empresa(
	idUsuario int primary key,
    nombre varchar(100) not null unique,
    localizacion varchar(100) not null,
    telefono varchar(100) not null,
    descripcion varchar(250) not null,
    foreign key(idUsuario) references usuario(idUsuario) on delete cascade
);

-- oferente hereda de usuario
create table oferente(
	idUsuario int primary key,
    nombre varchar(100) not null,
    apellidos varchar(100) not null,
    nacionalidad varchar(100) not null,
    telefono varchar(100) not null,
    residencia varchar(100) not null,
    foreign key(idUsuario) references usuario(idUsuario) on delete cascade
);
-- para los pdf
create table cv(
	idCv int primary key auto_increment,
    idUsuario int not null,
	nombreArchivo varchar(100) not null,
 	url varchar(255) not null,
 	fechaSubida varchar(100) not null,
 	tipo varchar(100) not null,
    foreign key(idUsuario) references usuario(idUsuario) on delete cascade
);
--
create table puesto(
	idPuesto int primary key auto_increment,
    idEmpresa int not null,
	descripcionGeneral varchar(100) not null,
	salarioOfrecido double not null,
     -- PUBLICO / PRIVADO
	tipoPublicacion varchar(255) not null,
	activo boolean not null,
	fechaRegistro datetime default CURRENT_TIMESTAMP,
    foreign key(idEmpresa) references empresa(idUsuario) on delete cascade
);
-- catalogo de skills
create table caracteristica(
	idCaracteristica int primary key auto_increment,
    nombre varchar(255) not null
);
-- tabkas relacionales
CREATE TABLE postulacion (
    idUsuario INT NOT NULL,
    idPuesto INT NOT NULL,
    fecha DATE NOT NULL,
    estado VARCHAR(50) DEFAULT 'PENDIENTE',
    PRIMARY KEY (idUsuario, idPuesto),
    FOREIGN KEY (idUsuario) REFERENCES oferente(idUsuario) ON DELETE CASCADE,
    FOREIGN KEY (idPuesto) REFERENCES puesto(idPuesto) ON DELETE CASCADE
);

-- Une Oferente con Característica
CREATE TABLE habilidad_oferente (
    idUsuario INT NOT NULL,
    idCaracteristica INT NOT NULL,
    nivel INT NOT NULL, -- Escala 1-5, por ejemplo
    PRIMARY KEY (idUsuario, idCaracteristica),
    FOREIGN KEY (idUsuario) REFERENCES oferente(idUsuario) ON DELETE CASCADE,
    FOREIGN KEY (idCaracteristica) REFERENCES caracteristica(idCaracteristica) ON DELETE CASCADE
);

-- Une Puesto con Característica
CREATE TABLE requisito_puesto (
    idPuesto INT NOT NULL,
    idCaracteristica INT NOT NULL,
    nivelDeseado INT NOT NULL,
    PRIMARY KEY (idPuesto, idCaracteristica),
    FOREIGN KEY (idPuesto) REFERENCES puesto(idPuesto) ON DELETE CASCADE,
    FOREIGN KEY (idCaracteristica) REFERENCES caracteristica(idCaracteristica) ON DELETE CASCADE
);

INSERT INTO usuario (correo, clave, estadoAprobacion)
VALUES ('empresa@test.com', '123', true);

-- Supongamos que ese id fue 1
INSERT INTO empresa (idUsuario, nombre, localizacion, telefono, descripcion)
VALUES (1, 'Empresa Test', 'CR', '8888-8888', 'Empresa de prueba');
