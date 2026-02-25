/*Práctica 1
Estudiantes: 
Juan Pablo Romero Vílchez
Nelly Alejandra Jimenez Mendez
*/



-- 1. Se procede a crear la base de datos practica_web
CREATE DATABASE practica_web;


-- 2. Seleccionamos la base que vamos a usar

USE practica_web;

-- 3. Se procede a crear la tabla de curso 

CREATE TABLE curso(
    id_curso INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    descripcion TEXT,
    creditos INT,
    estado BOOLEAN DEFAULT TRUE,
    imagen VARCHAR(255)
);

-- 4. Se procede a crearla tabla de estudiante 
CREATE TABLE estudiante (
    id_estudiante INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    correo VARCHAR(100) UNIQUE NOT NULL,
    edad INT,
    id_curso INT,
    CONSTRAINT fk_curso FOREIGN KEY (id_curso) 
        REFERENCES curso(id_curso) ON DELETE SET NULL
);

-- 5. Se procede a crear usuario y asignar permisos específicos sobre esta BD
-- Nota: Si el usuario ya existe, usa ALTER USER o ignora la creación

CREATE USER IF NOT EXISTS 'usuario_web'@'localhost' IDENTIFIED BY 'la_Clave';
GRANT ALL PRIVILEGES ON practica_web.* TO 'usuario_web'@'localhost';

