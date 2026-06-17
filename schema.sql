-- Script de inicialización de base de datos
CREATE DATABASE IF NOT EXISTS taller;
USE taller;

CREATE TABLE IF NOT EXISTS vehiculos (
    id INT PRIMARY KEY
);

CREATE TABLE IF NOT EXISTS ordenes_trabajo (
    id INT AUTO_INCREMENT PRIMARY KEY,
    id_vehiculo INT,
    descripcion_averia VARCHAR(255),
    estado VARCHAR(50),
    FOREIGN KEY (id_vehiculo) REFERENCES vehiculos(id)
);

-- Datos de prueba
INSERT IGNORE INTO vehiculos (id) VALUES (1), (2), (3);