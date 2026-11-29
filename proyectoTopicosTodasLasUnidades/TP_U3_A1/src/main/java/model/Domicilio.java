package model;

public class Domicilio
{

    private final ItemCatalogo estado;
    private final String municipio;
    private final String ciudad;
    private final String colonia;
    private final String calle;
    private final String numExterior;
    private final String numInterior;
    private final String codigoPostal;

    public Domicilio(ItemCatalogo estado, String municipio, String ciudad, String colonia, String calle, String numExterior, String numInterior, String codigoPostal)
    {
        this.estado = estado;
        this.municipio = municipio;
        this.ciudad = ciudad;
        this.colonia = colonia;
        this.calle = calle;
        this.numExterior = numExterior;
        this.numInterior = numInterior;
        this.codigoPostal = codigoPostal;
    }

    public ItemCatalogo getEstado()
    {
        return estado;
    }

    public String getMunicipio()
    {
        return municipio;
    }

    public String getCiudad()
    {
        return ciudad;
    }

    public String getColonia()
    {
        return colonia;
    }

    public String getCalle()
    {
        return calle;
    }

    public String getNumExterior()
    {
        return numExterior;
    }

    public String getNumInterior()
    {
        return numInterior;
    }

    public String getCodigoPostal()
    {
        return codigoPostal;
    }
}
