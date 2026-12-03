package model;

/**
 * Elemento de un catálogo: su clave en la base de datos y el nombre que se
 * muestra en combos y listas. Estados, carreras y materias usan un ID numérico;
 * sexo usa una clave de texto ('M' = Mujer, 'H' = Hombre).
 */
public class ItemCatalogo
{

    private final int id;
    private final String clave;
    private final String nombre;

    public ItemCatalogo(int id, String nombre)
    {
        this.id = id;
        this.clave = null;
        this.nombre = nombre;
    }

    public ItemCatalogo(String clave, String nombre)
    {
        this.id = 0;
        this.clave = clave;
        this.nombre = nombre;
    }

    public int getId()
    {
        return id;
    }

    public String getClave()
    {
        return clave;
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

    // Dos elementos son iguales si tienen el mismo ID y clave; así funciona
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
        ItemCatalogo item = (ItemCatalogo) otro;
        return id == item.id && java.util.Objects.equals(clave, item.clave);
    }

    @Override
    public int hashCode()
    {
        return java.util.Objects.hash(id, clave);
    }
}
