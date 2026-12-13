DROP DATABASE IF EXISTS libreria;
CREATE DATABASE libreria CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE libreria;

CREATE TABLE editorial (
                           id          INT             NOT NULL AUTO_INCREMENT,
                           nombre      VARCHAR(100)    NOT NULL,
                           pais        VARCHAR(50)     NOT NULL,
                           telefono    INT             NOT NULL,
                           PRIMARY KEY (id)
);

CREATE TABLE libro (
                       codigo              VARCHAR(8)      NOT NULL,
                       titulo              VARCHAR(150)    NOT NULL,
                       autor               VARCHAR(100)    NOT NULL,
                       fecha_lanzamiento   DATE            NOT NULL,
                       precio_base         INT             NOT NULL,
                       estado              VARCHAR(20)     NOT NULL,
                       tipo                VARCHAR(20)     NOT NULL,
                       paginas             INT             NULL,
                       tapa_dura           BOOLEAN         NULL,
                       edad_recomendada    INT             NULL,
                       interactivo         BOOLEAN         NULL,
                       id_editorial        INT             NOT NULL,
                       PRIMARY KEY (codigo),
                       FOREIGN KEY (id_editorial) REFERENCES editorial (id)
);

INSERT INTO editorial (nombre, pais, telefono)
VALUES ('Editorial Andes', 'Chile', 912345678);

INSERT INTO editorial (nombre, pais, telefono)
VALUES ('Ediciones del Sur', 'Argentina', 223456789);

INSERT INTO libro (codigo, titulo, autor, fecha_lanzamiento, precio_base, estado, tipo, paginas, tapa_dura, edad_recomendada, interactivo, id_editorial)
VALUES ('lib-0001', 'El viaje del faro', 'Marta Rivas', '2021-05-10', 12000, 'RECIBIDO', 'Novela',
        620, TRUE, NULL, NULL, 1);

INSERT INTO libro (codigo, titulo, autor, fecha_lanzamiento, precio_base, estado, tipo, paginas, tapa_dura, edad_recomendada, interactivo, id_editorial)
VALUES ('lib-0002', 'El gato y la luna', 'Pedro Lagos', '2023-09-01', 8000, 'EN_VENTA', 'Infantil',
        NULL, NULL, 3, TRUE, 2);