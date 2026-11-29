-- =============================================================================
--  02_DML_catalogos.sql
--  Datos de los catálogos (tomados de CatalogoController y de los formularios).
--
--  EJECUTAR CONECTADO COMO: TP_U3_AD / 123   (después de 01_DDL_esquema.sql)
--  Los IDs no se escriben: GENERATED ALWAYS AS IDENTITY los asigna en el
--  orden de inserción (1, 2, 3...). Se respeta el orden de los combos de la
--  aplicación, así el ID coincide con el índice seleccionado en cada combo.
--  Archivo guardado en UTF-8 (acentos).
-- =============================================================================

-- -----------------------------------------------------------------------------
--  SEXO
-- -----------------------------------------------------------------------------
INSERT INTO SEXO (DESCRIPCION) VALUES ('Masculino');
INSERT INTO SEXO (DESCRIPCION) VALUES ('Femenino');

-- -----------------------------------------------------------------------------
--  ESTADO (32 entidades federativas)
-- -----------------------------------------------------------------------------
INSERT INTO ESTADO (NOMBRE) VALUES ('Aguascalientes');
INSERT INTO ESTADO (NOMBRE) VALUES ('Baja California');
INSERT INTO ESTADO (NOMBRE) VALUES ('Baja California Sur');
INSERT INTO ESTADO (NOMBRE) VALUES ('Campeche');
INSERT INTO ESTADO (NOMBRE) VALUES ('Chiapas');
INSERT INTO ESTADO (NOMBRE) VALUES ('Chihuahua');
INSERT INTO ESTADO (NOMBRE) VALUES ('Ciudad de México');
INSERT INTO ESTADO (NOMBRE) VALUES ('Coahuila');
INSERT INTO ESTADO (NOMBRE) VALUES ('Colima');
INSERT INTO ESTADO (NOMBRE) VALUES ('Durango');
INSERT INTO ESTADO (NOMBRE) VALUES ('Estado de México');
INSERT INTO ESTADO (NOMBRE) VALUES ('Guanajuato');
INSERT INTO ESTADO (NOMBRE) VALUES ('Guerrero');
INSERT INTO ESTADO (NOMBRE) VALUES ('Hidalgo');
INSERT INTO ESTADO (NOMBRE) VALUES ('Jalisco');
INSERT INTO ESTADO (NOMBRE) VALUES ('Michoacán');
INSERT INTO ESTADO (NOMBRE) VALUES ('Morelos');
INSERT INTO ESTADO (NOMBRE) VALUES ('Nayarit');
INSERT INTO ESTADO (NOMBRE) VALUES ('Nuevo León');
INSERT INTO ESTADO (NOMBRE) VALUES ('Oaxaca');
INSERT INTO ESTADO (NOMBRE) VALUES ('Puebla');
INSERT INTO ESTADO (NOMBRE) VALUES ('Querétaro');
INSERT INTO ESTADO (NOMBRE) VALUES ('Quintana Roo');
INSERT INTO ESTADO (NOMBRE) VALUES ('San Luis Potosí');
INSERT INTO ESTADO (NOMBRE) VALUES ('Sinaloa');
INSERT INTO ESTADO (NOMBRE) VALUES ('Sonora');
INSERT INTO ESTADO (NOMBRE) VALUES ('Tabasco');
INSERT INTO ESTADO (NOMBRE) VALUES ('Tamaulipas');
INSERT INTO ESTADO (NOMBRE) VALUES ('Tlaxcala');
INSERT INTO ESTADO (NOMBRE) VALUES ('Veracruz');
INSERT INTO ESTADO (NOMBRE) VALUES ('Yucatán');
INSERT INTO ESTADO (NOMBRE) VALUES ('Zacatecas');

-- -----------------------------------------------------------------------------
--  CARRERA
-- -----------------------------------------------------------------------------
INSERT INTO CARRERA (NOMBRE) VALUES ('Ing. Sistemas Computacionales');
INSERT INTO CARRERA (NOMBRE) VALUES ('Ing. Química');
INSERT INTO CARRERA (NOMBRE) VALUES ('Ing. Industrial');
INSERT INTO CARRERA (NOMBRE) VALUES ('Ing. Gestión Empresarial');
INSERT INTO CARRERA (NOMBRE) VALUES ('Ing. Logística');

-- -----------------------------------------------------------------------------
--  MATERIA (catálogo de CatalogoController + checkboxes de los formularios)
-- -----------------------------------------------------------------------------
INSERT INTO MATERIA (NOMBRE) VALUES ('Matemáticas discretas');
INSERT INTO MATERIA (NOMBRE) VALUES ('Fundamentos de programación');
INSERT INTO MATERIA (NOMBRE) VALUES ('Física general');
INSERT INTO MATERIA (NOMBRE) VALUES ('Inglés I');
INSERT INTO MATERIA (NOMBRE) VALUES ('Química');
INSERT INTO MATERIA (NOMBRE) VALUES ('Cálculo diferencial');
INSERT INTO MATERIA (NOMBRE) VALUES ('Taller de ética');
INSERT INTO MATERIA (NOMBRE) VALUES ('Taller de investigación');
INSERT INTO MATERIA (NOMBRE) VALUES ('Ciencias naturales');
INSERT INTO MATERIA (NOMBRE) VALUES ('Investigación de operaciones');
INSERT INTO MATERIA (NOMBRE) VALUES ('Robótica');
INSERT INTO MATERIA (NOMBRE) VALUES ('Cálculo integral');

COMMIT;
