-- =============================================================================
--  03_DML_datos_prueba.sql
--  5 alumnos de prueba con su domicilio y sus materias.
--
--  EJECUTAR CONECTADO COMO: TP_U3_AD / 123   (después de 02_DML_catalogos.sql)
--  Los IDs de catálogo se buscan por nombre (subconsultas), no se escriben
--  a mano, porque los genera la columna IDENTITY.
-- =============================================================================

-- -----------------------------------------------------------------------------
--  ALUMNOS
-- -----------------------------------------------------------------------------
INSERT INTO ALUMNO (NO_CONTROL, NOMBRE, AP_PATERNO, AP_MATERNO, ID_SEXO, FECHA_NACIMIENTO,
                    CORREO, ID_CARRERA, SEMESTRE, PROMEDIO)
VALUES ('22130001', 'Ana Sofía', 'López', 'Martínez',
        (SELECT ID_SEXO FROM CAT_SEXOS WHERE DESCRIPCION = 'Femenino'),
        DATE '2004-03-15', 'ana.lopez@example.com',
        (SELECT ID_CARRERA FROM CAT_CARRERAS WHERE NOMBRE = 'Ing. Sistemas Computacionales'),
        5, 9.10);

INSERT INTO ALUMNO (NO_CONTROL, NOMBRE, AP_PATERNO, AP_MATERNO, ID_SEXO, FECHA_NACIMIENTO,
                    CORREO, ID_CARRERA, SEMESTRE, PROMEDIO)
VALUES ('22130002', 'Carlos Eduardo', 'Hernández', 'Ruiz',
        (SELECT ID_SEXO FROM CAT_SEXOS WHERE DESCRIPCION = 'Masculino'),
        DATE '2003-11-02', 'carlos.hernandez@example.com',
        (SELECT ID_CARRERA FROM CAT_CARRERAS WHERE NOMBRE = 'Ing. Industrial'),
        6, 8.45);

INSERT INTO ALUMNO (NO_CONTROL, NOMBRE, AP_PATERNO, AP_MATERNO, ID_SEXO, FECHA_NACIMIENTO,
                    CORREO, ID_CARRERA, SEMESTRE, PROMEDIO)
VALUES ('23130003', 'María Fernanda', 'García', 'Torres',
        (SELECT ID_SEXO FROM CAT_SEXOS WHERE DESCRIPCION = 'Femenino'),
        DATE '2005-07-21', 'maria.garcia@example.com',
        (SELECT ID_CARRERA FROM CAT_CARRERAS WHERE NOMBRE = 'Ing. Química'),
        3, 8.90);

INSERT INTO ALUMNO (NO_CONTROL, NOMBRE, AP_PATERNO, AP_MATERNO, ID_SEXO, FECHA_NACIMIENTO,
                    CORREO, ID_CARRERA, SEMESTRE, PROMEDIO)
VALUES ('23130004', 'José Luis', 'Ramírez', 'Castillo',
        (SELECT ID_SEXO FROM CAT_SEXOS WHERE DESCRIPCION = 'Masculino'),
        DATE '2005-01-09', 'jose.ramirez@example.com',
        (SELECT ID_CARRERA FROM CAT_CARRERAS WHERE NOMBRE = 'Ing. Sistemas Computacionales'),
        3, 7.80);

INSERT INTO ALUMNO (NO_CONTROL, NOMBRE, AP_PATERNO, AP_MATERNO, ID_SEXO, FECHA_NACIMIENTO,
                    CORREO, ID_CARRERA, SEMESTRE, PROMEDIO)
VALUES ('24130005', 'Valeria', 'Sánchez', 'Morales',
        (SELECT ID_SEXO FROM CAT_SEXOS WHERE DESCRIPCION = 'Femenino'),
        DATE '2006-09-30', 'valeria.sanchez@example.com',
        (SELECT ID_CARRERA FROM CAT_CARRERAS WHERE NOMBRE = 'Ing. Gestión Empresarial'),
        1, 9.50);


-- -----------------------------------------------------------------------------
--  DOMICILIOS (uno por alumno)
-- -----------------------------------------------------------------------------
INSERT INTO DOMICILIO (ID_ALUMNO, ID_ESTADO, MUNICIPIO, CIUDAD, COLONIA, CALLE,
                       NUM_EXTERIOR, NUM_INTERIOR, CODIGO_POSTAL)
VALUES ((SELECT ID_ALUMNO FROM ALUMNO WHERE NO_CONTROL = '22130001'),
        (SELECT ID_ESTADO FROM CAT_ESTADOS WHERE NOMBRE = 'Coahuila'),
        'Torreón', 'Torreón', 'Centro', 'Av. Morelos', '1250', NULL, '27000');

INSERT INTO DOMICILIO (ID_ALUMNO, ID_ESTADO, MUNICIPIO, CIUDAD, COLONIA, CALLE,
                       NUM_EXTERIOR, NUM_INTERIOR, CODIGO_POSTAL)
VALUES ((SELECT ID_ALUMNO FROM ALUMNO WHERE NO_CONTROL = '22130002'),
        (SELECT ID_ESTADO FROM CAT_ESTADOS WHERE NOMBRE = 'Durango'),
        'Gómez Palacio', 'Gómez Palacio', 'Centro', 'Calle Independencia', '340', 'B', '35000');

INSERT INTO DOMICILIO (ID_ALUMNO, ID_ESTADO, MUNICIPIO, CIUDAD, COLONIA, CALLE,
                       NUM_EXTERIOR, NUM_INTERIOR, CODIGO_POSTAL)
VALUES ((SELECT ID_ALUMNO FROM ALUMNO WHERE NO_CONTROL = '23130003'),
        (SELECT ID_ESTADO FROM CAT_ESTADOS WHERE NOMBRE = 'Nuevo León'),
        'Monterrey', 'Monterrey', 'Centro', 'Calle Zaragoza', '815', NULL, '64000');

INSERT INTO DOMICILIO (ID_ALUMNO, ID_ESTADO, MUNICIPIO, CIUDAD, COLONIA, CALLE,
                       NUM_EXTERIOR, NUM_INTERIOR, CODIGO_POSTAL)
VALUES ((SELECT ID_ALUMNO FROM ALUMNO WHERE NO_CONTROL = '23130004'),
        (SELECT ID_ESTADO FROM CAT_ESTADOS WHERE NOMBRE = 'Jalisco'),
        'Guadalajara', 'Guadalajara', 'Centro', 'Av. Juárez', '77', '3', '44100');

INSERT INTO DOMICILIO (ID_ALUMNO, ID_ESTADO, MUNICIPIO, CIUDAD, COLONIA, CALLE,
                       NUM_EXTERIOR, NUM_INTERIOR, CODIGO_POSTAL)
VALUES ((SELECT ID_ALUMNO FROM ALUMNO WHERE NO_CONTROL = '24130005'),
        (SELECT ID_ESTADO FROM CAT_ESTADOS WHERE NOMBRE = 'Ciudad de México'),
        'Coyoacán', 'Ciudad de México', 'Del Carmen', 'Calle Allende', '24', NULL, '04100');


-- -----------------------------------------------------------------------------
--  MATERIAS DE CADA ALUMNO (entre 1 y 7, como en la aplicación)
-- -----------------------------------------------------------------------------
-- Ana Sofía (5 materias)
INSERT INTO ALUMNO_MATERIA (ID_ALUMNO, ID_MATERIA)
SELECT A.ID_ALUMNO, M.ID_MATERIA
  FROM ALUMNO A, CAT_MATERIAS M
 WHERE A.NO_CONTROL = '22130001'
   AND M.NOMBRE IN ('Matemáticas discretas', 'Fundamentos de programación',
                    'Cálculo integral', 'Inglés I', 'Taller de investigación');

-- Carlos Eduardo (4 materias)
INSERT INTO ALUMNO_MATERIA (ID_ALUMNO, ID_MATERIA)
SELECT A.ID_ALUMNO, M.ID_MATERIA
  FROM ALUMNO A, CAT_MATERIAS M
 WHERE A.NO_CONTROL = '22130002'
   AND M.NOMBRE IN ('Investigación de operaciones', 'Física general',
                    'Taller de ética', 'Cálculo diferencial');

-- María Fernanda (6 materias)
INSERT INTO ALUMNO_MATERIA (ID_ALUMNO, ID_MATERIA)
SELECT A.ID_ALUMNO, M.ID_MATERIA
  FROM ALUMNO A, CAT_MATERIAS M
 WHERE A.NO_CONTROL = '23130003'
   AND M.NOMBRE IN ('Química', 'Cálculo diferencial', 'Física general',
                    'Ciencias naturales', 'Taller de ética', 'Inglés I');

-- José Luis (3 materias)
INSERT INTO ALUMNO_MATERIA (ID_ALUMNO, ID_MATERIA)
SELECT A.ID_ALUMNO, M.ID_MATERIA
  FROM ALUMNO A, CAT_MATERIAS M
 WHERE A.NO_CONTROL = '23130004'
   AND M.NOMBRE IN ('Fundamentos de programación', 'Matemáticas discretas', 'Robótica');

-- Valeria (7 materias, el máximo)
INSERT INTO ALUMNO_MATERIA (ID_ALUMNO, ID_MATERIA)
SELECT A.ID_ALUMNO, M.ID_MATERIA
  FROM ALUMNO A, CAT_MATERIAS M
 WHERE A.NO_CONTROL = '24130005'
   AND M.NOMBRE IN ('Taller de ética', 'Inglés I', 'Cálculo diferencial',
                    'Taller de investigación', 'Investigación de operaciones',
                    'Fundamentos de programación', 'Ciencias naturales');

COMMIT;
