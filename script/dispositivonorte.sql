DROP DATABASE IF EXISTS dispositivonorte;
CREATE DATABASE dispositivonorte CHARACTER SET utf8;
USE dispositivonorte;

CREATE TABLE cliente (
                         rut      VARCHAR(12)  NOT NULL,
                         nombre   VARCHAR(45) NOT NULL,
                         telefono VARCHAR(12)  NULL,
                         CONSTRAINT pk_cliente PRIMARY KEY (rut)
);

CREATE TABLE tipo_dispositivo (
                                  id_tipo     INT         NOT NULL,
                                  descripcion VARCHAR(20) NOT NULL,
                                  CONSTRAINT pk_tipo_dispositivo PRIMARY KEY (id_tipo)
);

INSERT INTO tipo_dispositivo
VALUES (1, 'TABLET'), (2, 'NOTEBOOK');


CREATE TABLE dispositivo (
                             codigoInterno   VARCHAR(6)  NOT NULL,
                             marca           VARCHAR(20)  NOT NULL,
                             modelo          VARCHAR(20)  NOT NULL,
                             almacenamiento  INT          NOT NULL,
                             estado          VARCHAR(15)  NOT NULL,
                             cliente         VARCHAR(12)  NOT NULL,
                             id_tipo            VARCHAR(8)  NOT NULL,
                             pantallaTactil  BOOLEAN      NULL,
                             tipoProcesador  VARCHAR(7)  NULL,
                             tieneLapiz      BOOLEAN      NULL,
                             tamanioPantalla DOUBLE       NULL,
                             CONSTRAINT pk_dispositivo PRIMARY KEY (codigoInterno),
                             CONSTRAINT fk_dispositivo_cliente FOREIGN KEY (cliente) REFERENCES cliente (rut),
                             CONSTRAINT fk_dispositivo_tipo FOREIGN KEY (id_tipo) REFERENCES tipo_dispositivo (id_tipo)
);