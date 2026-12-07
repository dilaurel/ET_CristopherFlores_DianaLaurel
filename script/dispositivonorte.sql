DROP DATABASE IF EXISTS dispositivonorte;
CREATE DATABASE dispositivonorte CHARACTER SET utf8;
USE dispositivonorte;

CREATE TABLE cliente (
                         id       INT          NOT NULL AUTO_INCREMENT,
                         rut      VARCHAR(12)  NOT NULL,
                         nombre   VARCHAR(45)  NOT NULL,
                         telefono VARCHAR(9)  NULL,
                         CONSTRAINT pk_cliente PRIMARY KEY (id),
                         CONSTRAINT uq_cliente_rut UNIQUE (rut)
);

CREATE TABLE tipo_dispositivo (
                                  id_tipo     INT         NOT NULL,
                                  descripcion VARCHAR(20) NOT NULL,
                                  CONSTRAINT pk_tipo_dispositivo PRIMARY KEY (id_tipo)
);

INSERT INTO tipo_dispositivo (id_tipo, descripcion) VALUES (1, 'NOTEBOOK');
INSERT INTO tipo_dispositivo (id_tipo, descripcion) VALUES (2, 'TABLET');


CREATE TABLE dispositivo (
                             codigoInterno   VARCHAR(6)   NOT NULL,
                             marca           VARCHAR(20)  NOT NULL,
                             modelo          VARCHAR(20)  NOT NULL,
                             almacenamiento  INT          NOT NULL,
                             estado          VARCHAR(15)  NOT NULL,
                             cliente         VARCHAR(12)  NOT NULL,
                             id_tipo         INT          NOT NULL,
                             pantallaTactil  BOOLEAN      NULL,        -- solo Tablet / subtipo
                             tipoProcesador  VARCHAR(7)   NULL,        -- solo Notebook / subtipo
                             tieneLapiz      BOOLEAN      NULL,        -- solo Tablet / subtipo
                             tamanioPantalla DOUBLE       NULL,        -- solo Notebook / subtipo
                             CONSTRAINT pk_dispositivo PRIMARY KEY (codigoInterno),
                             CONSTRAINT fk_dispositivo_cliente FOREIGN KEY (cliente) REFERENCES cliente (rut),
                             CONSTRAINT fk_dispositivo_tipo FOREIGN KEY (id_tipo) REFERENCES tipo_dispositivo (id_tipo)
);