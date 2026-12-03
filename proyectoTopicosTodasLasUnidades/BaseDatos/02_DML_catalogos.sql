-- =============================================================================
--  02_DML_catalogos.sql
--  Datos de los catálogos (tomados de CatalogoController y de los formularios).
--
--  EJECUTAR CONECTADO COMO: TP_U3_AD / 123   (después de 01_DDL_esquema.sql)
--  CAT_SEXOS lleva su clave fija ('M' / 'H'). En los demás catálogos los IDs
--  no se escriben: GENERATED ALWAYS AS IDENTITY los asigna en el orden de
--  inserción (1, 2, 3...), el mismo orden de los combos de la aplicación.
--  Archivo guardado en UTF-8 (acentos).
-- =============================================================================

-- -----------------------------------------------------------------------------
--  CAT_SEXOS
-- -----------------------------------------------------------------------------
INSERT INTO CAT_SEXOS (ID_SEXO, DESCRIPCION) VALUES ('M', 'Mujer');
INSERT INTO CAT_SEXOS (ID_SEXO, DESCRIPCION) VALUES ('H', 'Hombre');

-- -----------------------------------------------------------------------------
--  CAT_ESTADOS (32 entidades federativas)
-- -----------------------------------------------------------------------------
INSERT INTO CAT_ESTADOS (NOMBRE) VALUES ('Aguascalientes');
INSERT INTO CAT_ESTADOS (NOMBRE) VALUES ('Baja California');
INSERT INTO CAT_ESTADOS (NOMBRE) VALUES ('Baja California Sur');
INSERT INTO CAT_ESTADOS (NOMBRE) VALUES ('Campeche');
INSERT INTO CAT_ESTADOS (NOMBRE) VALUES ('Chiapas');
INSERT INTO CAT_ESTADOS (NOMBRE) VALUES ('Chihuahua');
INSERT INTO CAT_ESTADOS (NOMBRE) VALUES ('Ciudad de México');
INSERT INTO CAT_ESTADOS (NOMBRE) VALUES ('Coahuila');
INSERT INTO CAT_ESTADOS (NOMBRE) VALUES ('Colima');
INSERT INTO CAT_ESTADOS (NOMBRE) VALUES ('Durango');
INSERT INTO CAT_ESTADOS (NOMBRE) VALUES ('Estado de México');
INSERT INTO CAT_ESTADOS (NOMBRE) VALUES ('Guanajuato');
INSERT INTO CAT_ESTADOS (NOMBRE) VALUES ('Guerrero');
INSERT INTO CAT_ESTADOS (NOMBRE) VALUES ('Hidalgo');
INSERT INTO CAT_ESTADOS (NOMBRE) VALUES ('Jalisco');
INSERT INTO CAT_ESTADOS (NOMBRE) VALUES ('Michoacán');
INSERT INTO CAT_ESTADOS (NOMBRE) VALUES ('Morelos');
INSERT INTO CAT_ESTADOS (NOMBRE) VALUES ('Nayarit');
INSERT INTO CAT_ESTADOS (NOMBRE) VALUES ('Nuevo León');
INSERT INTO CAT_ESTADOS (NOMBRE) VALUES ('Oaxaca');
INSERT INTO CAT_ESTADOS (NOMBRE) VALUES ('Puebla');
INSERT INTO CAT_ESTADOS (NOMBRE) VALUES ('Querétaro');
INSERT INTO CAT_ESTADOS (NOMBRE) VALUES ('Quintana Roo');
INSERT INTO CAT_ESTADOS (NOMBRE) VALUES ('San Luis Potosí');
INSERT INTO CAT_ESTADOS (NOMBRE) VALUES ('Sinaloa');
INSERT INTO CAT_ESTADOS (NOMBRE) VALUES ('Sonora');
INSERT INTO CAT_ESTADOS (NOMBRE) VALUES ('Tabasco');
INSERT INTO CAT_ESTADOS (NOMBRE) VALUES ('Tamaulipas');
INSERT INTO CAT_ESTADOS (NOMBRE) VALUES ('Tlaxcala');
INSERT INTO CAT_ESTADOS (NOMBRE) VALUES ('Veracruz');
INSERT INTO CAT_ESTADOS (NOMBRE) VALUES ('Yucatán');
INSERT INTO CAT_ESTADOS (NOMBRE) VALUES ('Zacatecas');

-- -----------------------------------------------------------------------------
--  CAT_CARRERAS
-- -----------------------------------------------------------------------------
INSERT INTO CAT_CARRERAS (NOMBRE) VALUES ('Ing. Sistemas Computacionales');
INSERT INTO CAT_CARRERAS (NOMBRE) VALUES ('Ing. Química');
INSERT INTO CAT_CARRERAS (NOMBRE) VALUES ('Ing. Industrial');
INSERT INTO CAT_CARRERAS (NOMBRE) VALUES ('Ing. Gestión Empresarial');
INSERT INTO CAT_CARRERAS (NOMBRE) VALUES ('Ing. Logística');

-- -----------------------------------------------------------------------------
--  CAT_MATERIAS (catálogo de CatalogoController + checkboxes de los formularios)
-- -----------------------------------------------------------------------------
INSERT INTO CAT_MATERIAS (NOMBRE) VALUES ('Matemáticas discretas');
INSERT INTO CAT_MATERIAS (NOMBRE) VALUES ('Fundamentos de programación');
INSERT INTO CAT_MATERIAS (NOMBRE) VALUES ('Física general');
INSERT INTO CAT_MATERIAS (NOMBRE) VALUES ('Inglés I');
INSERT INTO CAT_MATERIAS (NOMBRE) VALUES ('Química');
INSERT INTO CAT_MATERIAS (NOMBRE) VALUES ('Cálculo diferencial');
INSERT INTO CAT_MATERIAS (NOMBRE) VALUES ('Taller de ética');
INSERT INTO CAT_MATERIAS (NOMBRE) VALUES ('Taller de investigación');
INSERT INTO CAT_MATERIAS (NOMBRE) VALUES ('Ciencias naturales');
INSERT INTO CAT_MATERIAS (NOMBRE) VALUES ('Investigación de operaciones');
INSERT INTO CAT_MATERIAS (NOMBRE) VALUES ('Robótica');
INSERT INTO CAT_MATERIAS (NOMBRE) VALUES ('Cálculo integral');

COMMIT;
