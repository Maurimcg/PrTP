package database;

import exception.AppException;
import exception.MensajesError;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.ItemCatalogo;

public class CatalogoDAO
{

    public List<ItemCatalogo> obtenerSexos() throws AppException
    {
        return consultarCatalogo("SELECT ID_SEXO, DESCRIPCION FROM CAT_SEXOS "
                + "ORDER BY ID_SEXO");
    }

    public List<ItemCatalogo> obtenerEstados() throws AppException
    {
        return consultarCatalogo("SELECT ID_ESTADO, NOMBRE FROM CAT_ESTADOS "
                + "ORDER BY ID_ESTADO");
    }

    public List<ItemCatalogo> obtenerCarreras() throws AppException
    {
        return consultarCatalogo("SELECT ID_CARRERA, NOMBRE FROM CAT_CARRERAS "
                + "WHERE ESTATUS = 'A' ORDER BY ID_CARRERA");
    }

    public List<ItemCatalogo> obtenerMaterias() throws AppException
    {
        return consultarCatalogo("SELECT ID_MATERIA, NOMBRE FROM CAT_MATERIAS "
                + "WHERE ESTATUS = 'A' ORDER BY ID_MATERIA");
    }

    // Todas las consultas de catálogo regresan (ID, NOMBRE)
    private List<ItemCatalogo> consultarCatalogo(String sql) throws AppException
    {
        List<ItemCatalogo> lista = new ArrayList<>();
        try (Connection con = Conexion.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery())
        {
            while (rs.next())
            {
                lista.add(new ItemCatalogo(rs.getInt(1), rs.getString(2)));
            }
        } catch (SQLException e)
        {
            throw new AppException(MensajesError.traducir(e), e);
        }
        return lista;
    }
}
