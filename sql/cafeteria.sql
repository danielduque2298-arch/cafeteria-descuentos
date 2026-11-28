-- Script de base de datos para la aplicacion de descuentos de la cafeteria (MySQL)
CREATE DATABASE IF NOT EXISTS cafeteria CHARACTER SET utf8mb4;
USE cafeteria;

CREATE TABLE IF NOT EXISTS pedidos (
    id            INT AUTO_INCREMENT PRIMARY KEY,
    fecha         DATETIME      NOT NULL,
    cliente       VARCHAR(100)  NOT NULL,
    tipo_cliente  VARCHAR(30)   NOT NULL,
    subtotal      DECIMAL(10,2) NOT NULL,
    descuento     DECIMAL(10,2) NOT NULL,
    total         DECIMAL(10,2) NOT NULL
);
