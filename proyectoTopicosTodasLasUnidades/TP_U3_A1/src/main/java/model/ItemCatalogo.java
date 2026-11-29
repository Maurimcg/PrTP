package model;

/**
 * Elemento de un catálogo (sexo, estado, carrera o materia): su ID en la base
 * de datos y el nombre que se muestra en combos y listas.
 */
public class ItemCatalogo
{

    private final int id;
    private final String nombre;

    public ItemCatalogo(int id, String nombre)
    {
        this.id = id;
        this.nombre = nombre;
    }

    public int getId()
    {
        return id;
    }

    public String getNombre()
    {
        return nombre;
    }

    @Override
    public String toString()
    {
        return nombre;
    }

    // Dos elementos son iguales si tienen el mismo ID; así funciona
    // combo.setSelectedItem(...) con el objeto que viene de la base.
    @Override
    public boolean equals(Object otro)
    {
        if (this == otro)
        {
            return true;
        }
        if (!(otro instanceof ItemCatalogo))
        {
            return false;
        }
        return id == ((ItemCatalogo) otro).id;
    }

    @Override
    public int hashCode()
    {
        return Integer.hashCode(id);
    }
}
