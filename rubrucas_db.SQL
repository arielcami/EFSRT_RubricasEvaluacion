CREATE DATABASE IF NOT EXISTS rubricas_db;

USE rubricas_db;

CREATE TABLE rol (
    id SMALLINT PRIMARY KEY AUTO_INCREMENT,
    nombre VARCHAR(25) NOT NULL
);
INSERT INTO rol (nombre) VALUES ('ADMIN'), ('TEACHER'), ('STUDENT');

CREATE TABLE tipo_documento (
    id SMALLINT PRIMARY KEY AUTO_INCREMENT,
    nombre VARCHAR(25) NOT NULL
);
INSERT INTO tipo_documento (nombre) VALUES ('Dni'), ('Carnet de Extranjería'), ('Pasaporte'), ('Brevete'), ('Partida');


CREATE TABLE usuario (
    id INT NOT NULL AUTO_INCREMENT,
    sexo CHAR(1) NOT NULL, -- M o F
    nombre VARCHAR(40) NOT NULL,
    segundo_nombre VARCHAR(40),
    apellido_paterno VARCHAR(40) NOT NULL,
    apellido_materno VARCHAR(40),
    telefono VARCHAR(13),
    tipo_documento SMALLINT NOT NULL,
    numero_documento VARCHAR(15) NOT NULL,
    email VARCHAR(40) NOT NULL,
    `password` VARCHAR(160) NOT NULL, -- irá cifrada con BCrypt
    rol SMALLINT NOT NULL,
    estado BIT(1) NOT NULL,
    creado_en TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    actualizado_en TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    UNIQUE KEY unique_user (numero_documento, email),
    CONSTRAINT fk_usuario_tipo_documento FOREIGN KEY (tipo_documento) REFERENCES tipo_documento(id),
    CONSTRAINT fk_usuario_rol FOREIGN KEY (rol) REFERENCES rol(id)
);