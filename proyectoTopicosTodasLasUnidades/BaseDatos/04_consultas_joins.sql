-- =============================================================================
--  04_consultas_joins.sql
--  Consultas con JOIN sobre el esquema TP_U3_AD.
--
--  EJECUTAR CONECTADO COMO: TP_U3_AD / 123   (después de 03_DML_datos_prueba.sql)
-- =============================================================================
SET LINESIZE 250
SET PAGESIZE 100

-- 1. Alumnos con su carrera y sexo (INNER JOIN)
SELECT A.NO_CONTROL,
       A.NOMBRE || ' ' || A.AP_PATERNO || ' ' || A.AP_MATERNO AS ALUMNO,
       C.NOMBRE      AS CARRERA,
       S.DESCRIPCION AS SEXO,
       A.SEMESTRE,
       A.PROMEDIO
  FROM ALUMNO A
  JOIN CARRERA C ON C.ID_CARRERA = A.ID_CARRERA
  JOIN SEXO    S ON S.ID_SEXO    = A.ID_SEXO
 WHERE A.ESTATUS = 'A'
 ORDER BY C.NOMBRE, A.AP_PATERNO;


-- 2. Total de alumnos por carrera y sexo (JOIN + GROUP BY)
SELECT C.NOMBRE      AS CARRERA,
       S.DESCRIPCION AS SEXO,
       COUNT(*)      AS TOTAL_ALUMNOS
  FROM ALUMNO A
  JOIN CARRERA C ON C.ID_CARRERA = A.ID_CARRERA
  JOIN SEXO    S ON S.ID_SEXO    = A.ID_SEXO
 WHERE A.ESTATUS = 'A'
 GROUP BY C.NOMBRE, S.DESCRIPCION
 ORDER BY C.NOMBRE, S.DESCRIPCION;


-- 3. Mujeres inscritas en Ing. Sistemas Computacionales (filtro por carrera y sexo)
SELECT A.NO_CONTROL,
       A.NOMBRE || ' ' || A.AP_PATERNO || ' ' || A.AP_MATERNO AS ALUMNO,
       A.CORREO
  FROM ALUMNO A
  JOIN CARRERA C ON C.ID_CARRERA = A.ID_CARRERA
  JOIN SEXO    S ON S.ID_SEXO    = A.ID_SEXO
 WHERE C.NOMBRE = 'Ing. Sistemas Computacionales'
   AND S.DESCRIPCION = 'Femenino'
   AND A.ESTATUS = 'A';


-- 4. Alumnos con su domicilio completo (ALUMNO + DOMICILIO + ESTADO)
SELECT A.NO_CONTROL,
       A.NOMBRE || ' ' || A.AP_PATERNO AS ALUMNO,
       D.CALLE || ' ' || D.NUM_EXTERIOR
         || NVL2(D.NUM_INTERIOR, ' Int. ' || D.NUM_INTERIOR, '') AS DIRECCION,
       D.COLONIA,
       D.CODIGO_POSTAL AS CP,
       D.MUNICIPIO,
       D.CIUDAD,
       E.NOMBRE        AS ESTADO
  FROM ALUMNO A
  JOIN DOMICILIO D ON D.ID_ALUMNO = A.ID_ALUMNO
  JOIN ESTADO    E ON E.ID_ESTADO = D.ID_ESTADO
 ORDER BY E.NOMBRE;


-- 5. Materias de cada alumno en una sola fila (ALUMNO + ALUMNO_MATERIA + MATERIA)
SELECT A.NO_CONTROL,
       A.NOMBRE || ' ' || A.AP_PATERNO AS ALUMNO,
       COUNT(*) AS NUM_MATERIAS,
       LISTAGG(M.NOMBRE, ', ') WITHIN GROUP (ORDER BY M.NOMBRE) AS MATERIAS
  FROM ALUMNO A
  JOIN ALUMNO_MATERIA AM ON AM.ID_ALUMNO = A.ID_ALUMNO
  JOIN MATERIA        M  ON M.ID_MATERIA = AM.ID_MATERIA
 GROUP BY A.NO_CONTROL, A.NOMBRE, A.AP_PATERNO
 ORDER BY A.NO_CONTROL;


-- 6. Alumnos inscritos por materia, incluyendo materias sin alumnos (LEFT JOIN)
SELECT M.NOMBRE            AS MATERIA,
       COUNT(AM.ID_ALUMNO) AS ALUMNOS_INSCRITOS
  FROM MATERIA M
  LEFT JOIN ALUMNO_MATERIA AM ON AM.ID_MATERIA = M.ID_MATERIA
 GROUP BY M.NOMBRE
 ORDER BY ALUMNOS_INSCRITOS DESC, M.NOMBRE;


-- 7. Carreras activas con número de alumnos y promedio general (LEFT JOIN)
--    Las carreras sin alumnos aparecen con 0.
SELECT C.NOMBRE                   AS CARRERA,
       COUNT(A.ID_ALUMNO)         AS TOTAL_ALUMNOS,
       NVL(ROUND(AVG(A.PROMEDIO), 2), 0) AS PROMEDIO_GENERAL
  FROM CARRERA C
  LEFT JOIN ALUMNO A ON A.ID_CARRERA = C.ID_CARRERA
                    AND A.ESTATUS = 'A'
 WHERE C.ESTATUS = 'A'
 GROUP BY C.NOMBRE
 ORDER BY TOTAL_ALUMNOS DESC, C.NOMBRE;


-- 8. Vista completa: alumno, sexo, carrera, estado y número de materias
SELECT A.NO_CONTROL,
       A.NOMBRE || ' ' || A.AP_PATERNO || ' ' || A.AP_MATERNO AS ALUMNO,
       S.DESCRIPCION AS SEXO,
       C.NOMBRE      AS CARRERA,
       E.NOMBRE      AS ESTADO,
       (SELECT COUNT(*) FROM ALUMNO_MATERIA AM WHERE AM.ID_ALUMNO = A.ID_ALUMNO) AS NUM_MATERIAS
  FROM ALUMNO A
  JOIN SEXO      S ON S.ID_SEXO    = A.ID_SEXO
  JOIN CARRERA   C ON C.ID_CARRERA = A.ID_CARRERA
  LEFT JOIN DOMICILIO D ON D.ID_ALUMNO = A.ID_ALUMNO
  LEFT JOIN ESTADO    E ON E.ID_ESTADO = D.ID_ESTADO
 ORDER BY A.NO_CONTROL;
