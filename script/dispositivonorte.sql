DROP DATABASE IF EXISTS dispositivonorte;
CREATE DATABASE dispositivonorte CHARACTER SET utf8;
USE dispositivonorte;

CREATE TABLE cliente (
                         rut      VARCHAR(12)  NOT NULL,
                         nombre   VARCHAR(45) NOT NULL,
                         telefono VARCHAR(12)  NULL,
                         CONSTRAINT pk_cliente PRIMARY KEY (rut)
);

CREATE TABLE dispositivo (
                             codigoInterno   VARCHAR(6)  NOT NULL,
                             marca           VARCHAR(20)  NOT NULL,
                             modelo          VARCHAR(20)  NOT NULL,
                             almacenamiento  INT          NOT NULL,
                             estado          VARCHAR(15)  NOT NULL,
                             cliente         VARCHAR(12)  NOT NULL,
                             pantallaTactil  BOOLEAN      NULL,
                             tipoProcesador  VARCHAR(7)  NULL,
                             tieneLapiz      BOOLEAN      NULL,
                             tamanioPantalla DOUBLE       NULL,
                             tipo            VARCHAR(8)  NOT NULL,
                             CONSTRAINT pk_dispositivo PRIMARY KEY (codigoInterno),
                             CONSTRAINT fk_dispositivo_cliente FOREIGN KEY (cliente) REFERENCES cliente (rut)
);