-- =============================================================================
--  00_crear_usuario.sql
--  Crea el usuario/esquema TP_U3_AD (contraseña 123) para Oracle 19c.
--
--  EJECUTAR CONECTADO COMO: SYSTEM (o SYS AS SYSDBA)
--  Base de datos 19c sin PDB (non-CDB).
--  Si aparece ORA-65096, la base es CDB: conéctate a la PDB antes de ejecutar.
--
--  Si TP_U3_AD tiene una sesión abierta, ciérrala antes de ejecutar
--  (de lo contrario el DROP USER falla con ORA-01940).
-- =============================================================================

-- Borrado del usuario (y de todos sus objetos) si ya existe
BEGIN
   EXECUTE IMMEDIATE 'DROP USER TP_U3_AD CASCADE';
EXCEPTION
   WHEN OTHERS THEN
      IF SQLCODE != -1918 THEN   -- ORA-01918: el usuario no existe
         RAISE;
      END IF;
END;
/

-- La contraseña va entre comillas dobles porque empieza con un número
CREATE USER TP_U3_AD IDENTIFIED BY "123"
   DEFAULT TABLESPACE USERS
   TEMPORARY TABLESPACE TEMP
   QUOTA UNLIMITED ON USERS;

-- CONNECT  = iniciar sesión
-- RESOURCE = crear tablas, secuencias, triggers, procedimientos
GRANT CONNECT, RESOURCE TO TP_U3_AD;
