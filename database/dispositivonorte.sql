CREATE DATABASE IF NOT EXISTS `dispositivo_norte`;
USE `dispositivo_norte`;

DROP TABLE IF EXISTS `dispositivo`;
DROP TABLE IF EXISTS `cliente`;

CREATE TABLE `cliente` (
                           `id` int(11) NOT NULL AUTO_INCREMENT,
                           `rut` varchar(12) NOT NULL,
                           `nombre` varchar(100) NOT NULL,
                           `telefono` varchar(20) NOT NULL,
                           PRIMARY KEY (`id`),
                           UNIQUE KEY `rut` (`rut`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE `dispositivo` (
                               `codigoInterno` varchar(20) NOT NULL,
                               `marca` varchar(50) NOT NULL,
                               `modelo` varchar(80) NOT NULL,
                               `almacenamiento` int(11) NOT NULL,
                               `estado` varchar(30) NOT NULL,
                               `cliente` varchar(12) NOT NULL,
                               `pantallaTactil` tinyint(1) DEFAULT NULL,
                               `tipoProcesador` varchar(20) DEFAULT NULL,
                               `tieneLapiz` tinyint(1) DEFAULT NULL,
                               `tamanioPantalla` decimal(4,2) DEFAULT NULL,
                               `tipo` varchar(20) NOT NULL,
                               PRIMARY KEY (`codigoInterno`),
                               KEY `fk_dispositivo_cliente` (`cliente`),
                               CONSTRAINT `fk_dispositivo_cliente` FOREIGN KEY (`cliente`) REFERENCES `cliente` (`rut`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;