package controller;

import database.CatalogoDAO;
import exception.AppException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import model.ItemCatalogo;

public class CatalogoController
{

    private final CatalogoDAO catalogoDAO = new CatalogoDAO();

    // En los combos, la primera opción (ID 0) es "Seleccione..."
    public List<ItemCatalogo> obtenerEstados() throws AppException
    {
        List<ItemCatalogo> estados = new ArrayList<>();
        estados.add(new ItemCatalogo(0, "Seleccione un estado"));
        estados.addAll(catalogoDAO.obtenerEstados());
        return estados;
    }

    public List<ItemCatalogo> obtenerSexo() throws AppException
    {
        List<ItemCatalogo> sexos = new ArrayList<>();
        sexos.add(new ItemCatalogo(0, "Seleccione un sexo"));
        sexos.addAll(catalogoDAO.obtenerSexos());
        return sexos;
    }

    public List<ItemCatalogo> obtenerCarrera() throws AppException
    {
        List<ItemCatalogo> carreras = new ArrayList<>();
        carreras.add(new ItemCatalogo(0, "Seleccione una carrera"));
        carreras.addAll(catalogoDAO.obtenerCarreras());
        return carreras;
    }

    public List<ItemCatalogo> obtenerMaterias() throws AppException
    {
        return catalogoDAO.obtenerMaterias();
    }

    // El semestre no es tabla de catálogo: se guarda como número (1 a 12)
    public List<String> obtenerSemestres()
    {
        return Arrays.asList("Seleccione un semestre",
                "Primero",
                "Segundo",
                "Tercero",
                "Cuarto",
                "Quinto",
                "Sexto",
                "Séptimo",
                "Octavo",
                "Noveno",
                "Décimo",
                "Onceavo",
                "Doceavo");
    }
}
