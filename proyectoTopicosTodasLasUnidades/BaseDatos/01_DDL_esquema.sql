-- =============================================================================
--  01_DDL_esquema.sql
--  Esquema del Sistema de Control Escolar (proyecto TP_U3_A1) - Oracle 19c
--
--  EJECUTAR CONECTADO COMO: TP_U3_AD / 123
--  Orden de ejecución: 00 -> 01 -> 02 -> 03 -> 04
--  Para reiniciar todo basta con volver a ejecutar desde este script.
--
--  Modelo (las tablas de catálogo llevan el prefijo CAT_):
--
--     CAT_SEXOS 1 ──< N ALUMNO >── N ─ 1 CAT_CARRERAS
--                         │ 1
--               ┌─────────┴──────────┐
--               │ 1                  │ N
--           DOMICILIO          ALUMNO_MATERIA >── N ─ 1 CAT_MATERIAS
--               │ N
--               └──> 1 CAT_ESTADOS
--
--  * ALUMNO - CAT_MATERIAS es N:M (un alumno lleva varias materias y una
--    materia la llevan varios alumnos), por eso se resuelve con ALUMNO_MATERIA.
--  * ALUMNO - DOMICILIO es 1:1 (UNIQUE en DOMICILIO.NO_CONTROL).
--  * El alumno se identifica por su número de control (NO_CONTROL es la
--    llave primaria de ALUMNO y la llave foránea en DOMICILIO y ALUMNO_MATERIA).
--
--  GENERATED ALWAYS AS IDENTITY (el ID se genera solo y va sumando):
--    CAT_ESTADOS, CAT_CARRERAS, CAT_MATERIAS y DOMICILIO.
--    No lo llevan: CAT_SEXOS (su clave es fija: 'M' Mujer, 'H' Hombre),
--    ALUMNO (su llave es el número de control que asigna la escuela) ni
--    ALUMNO_MATERIA (su llave es la pareja NO_CONTROL + ID_MATERIA, que además
--    evita inscribir la misma materia dos veces al mismo alumno).
--
--  Columna ESTATUS ('A' = Activo, 'I' = Inactivo):
--    ALUMNO       : la baja de un alumno es lógica, no se borra su historial.
--    CAT_CARRERAS : una carrera puede dejar de ofertarse, pero los alumnos
--                   que ya la cursan siguen apuntando a ella.
--    CAT_MATERIAS : igual que carrera, se puede retirar del catálogo sin
--                   romper las inscripciones existentes.
--    No la llevan CAT_SEXOS y CAT_ESTADOS (catálogos fijos que no cambian),
--    DOMICILIO (depende del alumno y sigue su estatus) ni ALUMNO_MATERIA
--    (es solo la relación; si el alumno deja la materia se borra la fila).
-- =============================================================================


-- -----------------------------------------------------------------------------
--  BORRADO DE OBJETOS (de hijas a padres).
--  La primera vez cada DROP marca ORA-00942 (la tabla no existe): es normal,
--  el script continúa con la creación.
-- -----------------------------------------------------------------------------
DROP TABLE ALUMNO_MATERIA CASCADE CONSTRAINTS PURGE;
DROP TABLE DOMICILIO      CASCADE CONSTRAINTS PURGE;
DROP TABLE ALUMNO         CASCADE CONSTRAINTS PURGE;
DROP TABLE CAT_MATERIAS   CASCADE CONSTRAINTS PURGE;
DROP TABLE CAT_CARRERAS   CASCADE CONSTRAINTS PURGE;
DROP TABLE CAT_ESTADOS    CASCADE CONSTRAINTS PURGE;
DROP TABLE CAT_SEXOS      CASCADE CONSTRAINTS PURGE;


-- -----------------------------------------------------------------------------
--  CATÁLOGOS
-- -----------------------------------------------------------------------------
-- Clave fija de una letra: 'M' = Mujer, 'H' = Hombre
CREATE TABLE CAT_SEXOS (
   ID_SEXO      CHAR(1)       NOT NULL,
   DESCRIPCION  VARCHAR2(15)  NOT NULL,
   CONSTRAINT PK_CAT_SEXOS             PRIMARY KEY (ID_SEXO),
   CONSTRAINT UQ_CAT_SEXOS_DESCRIPCION UNIQUE (DESCRIPCION),
   CONSTRAINT CK_CAT_SEXOS_ID          CHECK (ID_SEXO IN ('M', 'H'))
);

CREATE TABLE CAT_ESTADOS (
   ID_ESTADO  NUMBER(2)     GENERATED ALWAYS AS IDENTITY,
   NOMBRE     VARCHAR2(30)  NOT NULL,
   CONSTRAINT PK_CAT_ESTADOS        PRIMARY KEY (ID_ESTADO),
   CONSTRAINT UQ_CAT_ESTADOS_NOMBRE UNIQUE (NOMBRE)
);

CREATE TABLE CAT_CARRERAS (
   ID_CARRERA  NUMBER(4)     GENERATED ALWAYS AS IDENTITY,
   NOMBRE      VARCHAR2(60)  NOT NULL,
   ESTATUS     CHAR(1)       DEFAULT 'A' NOT NULL,
   CONSTRAINT PK_CAT_CARRERAS         PRIMARY KEY (ID_CARRERA),
   CONSTRAINT UQ_CAT_CARRERAS_NOMBRE  UNIQUE (NOMBRE),
   CONSTRAINT CK_CAT_CARRERAS_ESTATUS CHECK (ESTATUS IN ('A', 'I'))
);

CREATE TABLE CAT_MATERIAS (
   ID_MATERIA  NUMBER(4)     GENERATED ALWAYS AS IDENTITY,
   NOMBRE      VARCHAR2(60)  NOT NULL,
   ESTATUS     CHAR(1)       DEFAULT 'A' NOT NULL,
   CONSTRAINT PK_CAT_MATERIAS         PRIMARY KEY (ID_MATERIA),
   CONSTRAINT UQ_CAT_MATERIAS_NOMBRE  UNIQUE (NOMBRE),
   CONSTRAINT CK_CAT_MATERIAS_ESTATUS CHECK (ESTATUS IN ('A', 'I'))
);


-- -----------------------------------------------------------------------------
--  ALUMNO
--  Reglas tomadas de ValidadorAlumno y AlumnoController:
--    - El número de control identifica al alumno (llave primaria).
--    - Correo único sin distinguir mayúsculas (equalsIgnoreCase) y con
--      el mismo formato que valida la aplicación.
--    - Semestre de 1 a 12, promedio de 0 a 10.
-- -----------------------------------------------------------------------------
CREATE TABLE ALUMNO (
   NO_CONTROL        VARCHAR2(10)   NOT NULL,
   NOMBRE            VARCHAR2(50)   NOT NULL,
   AP_PATERNO        VARCHAR2(50)   NOT NULL,
   AP_MATERNO        VARCHAR2(50)   NOT NULL,
   ID_SEXO           CHAR(1)        NOT NULL,
   FECHA_NACIMIENTO  DATE           NOT NULL,
   CORREO            VARCHAR2(100)  NOT NULL,
   ID_CARRERA        NUMBER(4)      NOT NULL,
   SEMESTRE          NUMBER(2)      NOT NULL,
   PROMEDIO          NUMBER(4,2)    NOT NULL,
   ESTATUS           CHAR(1)        DEFAULT 'A' NOT NULL,
   CONSTRAINT PK_ALUMNO            PRIMARY KEY (NO_CONTROL),
   CONSTRAINT FK_ALUMNO_SEXO       FOREIGN KEY (ID_SEXO)    REFERENCES CAT_SEXOS (ID_SEXO),
   CONSTRAINT FK_ALUMNO_CARRERA    FOREIGN KEY (ID_CARRERA) REFERENCES CAT_CARRERAS (ID_CARRERA),
   CONSTRAINT CK_ALUMNO_SEMESTRE   CHECK (SEMESTRE BETWEEN 1 AND 12),
   CONSTRAINT CK_ALUMNO_PROMEDIO   CHECK (PROMEDIO BETWEEN 0 AND 10),
   CONSTRAINT CK_ALUMNO_CORREO     CHECK (REGEXP_LIKE(CORREO, '^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\.[A-Za-z]{2,}$')),
   CONSTRAINT CK_ALUMNO_ESTATUS    CHECK (ESTATUS IN ('A', 'I'))
);

-- Correo único sin importar mayúsculas/minúsculas
CREATE UNIQUE INDEX UQ_ALUMNO_CORREO ON ALUMNO (LOWER(CORREO));


-- -----------------------------------------------------------------------------
--  DOMICILIO (1:1 con ALUMNO)
--  Campos del panel "DOMICILIO" de VentanaAlta. Número interior es opcional.
--  Si se borra físicamente un alumno, su domicilio se borra con él.
-- -----------------------------------------------------------------------------
CREATE TABLE DOMICILIO (
   ID_DOMICILIO   NUMBER(10)    GENERATED ALWAYS AS IDENTITY,
   NO_CONTROL     VARCHAR2(10)  NOT NULL,
   ID_ESTADO      NUMBER(2)     NOT NULL,
   MUNICIPIO      VARCHAR2(60)  NOT NULL,
   CIUDAD         VARCHAR2(60)  NOT NULL,
   COLONIA        VARCHAR2(60)  NOT NULL,
   CALLE          VARCHAR2(80)  NOT NULL,
   NUM_EXTERIOR   VARCHAR2(10)  NOT NULL,
   NUM_INTERIOR   VARCHAR2(10),
   CODIGO_POSTAL  CHAR(5)       NOT NULL,
   CONSTRAINT PK_DOMICILIO        PRIMARY KEY (ID_DOMICILIO),
   CONSTRAINT UQ_DOMICILIO_ALUMNO UNIQUE (NO_CONTROL),
   CONSTRAINT FK_DOMICILIO_ALUMNO FOREIGN KEY (NO_CONTROL) REFERENCES ALUMNO (NO_CONTROL) ON DELETE CASCADE,
   CONSTRAINT FK_DOMICILIO_ESTADO FOREIGN KEY (ID_ESTADO) REFERENCES CAT_ESTADOS (ID_ESTADO),
   CONSTRAINT CK_DOMICILIO_CP     CHECK (REGEXP_LIKE(CODIGO_POSTAL, '^[0-9]{5}$'))
);


-- -----------------------------------------------------------------------------
--  ALUMNO_MATERIA (N:M entre ALUMNO y CAT_MATERIAS)
--  El máximo de 7 materias por alumno lo sigue validando la aplicación.
-- -----------------------------------------------------------------------------
CREATE TABLE ALUMNO_MATERIA (
   NO_CONTROL  VARCHAR2(10)  NOT NULL,
   ID_MATERIA  NUMBER(4)     NOT NULL,
   CONSTRAINT PK_ALUMNO_MATERIA PRIMARY KEY (NO_CONTROL, ID_MATERIA),
   CONSTRAINT FK_AM_ALUMNO      FOREIGN KEY (NO_CONTROL) REFERENCES ALUMNO (NO_CONTROL) ON DELETE CASCADE,
   CONSTRAINT FK_AM_MATERIA     FOREIGN KEY (ID_MATERIA) REFERENCES CAT_MATERIAS (ID_MATERIA)
);
