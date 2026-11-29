package database;

import java.sql.Connection;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Ejecutar este archivo (Run File) para comprobar la conexión a Oracle.
 */
public class PruebaConexion
{

    private static final Logger log = LoggerFactory.getLogger(PruebaConexion.class);

    public static void main(String[] args)
    {
        try (Connection con = Conexion.obtenerConexion())
        {
            log.info("Respuesta de BD: {}", con.isValid(2));
        } catch (Exception e)
        {
            log.error("Error al conectar: {}", e.getMessage());
        }
    }
}
