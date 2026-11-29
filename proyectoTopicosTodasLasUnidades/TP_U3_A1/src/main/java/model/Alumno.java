package model;

import java.util.Date;
import java.util.List;

public class Alumno
{

    private String nombre;
    private String apPaterno;
    private String apMaterno;
    private ItemCatalogo sexo;
    private Date fechaNacimiento;
    private String noControl;
    private String correo;
    private ItemCatalogo carrera;
    private int semestre;
    private double promedio;
    private List<ItemCatalogo> materias;
    private Domicilio domicilio;

    public Alumno(String nombre, String apPaterno, String apMaterno, ItemCatalogo sexo, Date fechaNacimiento, String noControl, String correo, ItemCatalogo carrera, int semestre, double promedio, List<ItemCatalogo> materias, Domicilio domicilio)
    {
        this.nombre = nombre;
        this.apPaterno = apPaterno;
        this.apMaterno = apMaterno;
        this.sexo = sexo;
        this.fechaNacimiento = fechaNacimiento;
        this.noControl = noControl;
        this.correo = correo;
        this.carrera = carrera;
        this.semestre = semestre;
        this.promedio = promedio;
        this.materias = materias;
        this.domicilio = domicilio;
    }

    public String getNombreCompleto()
    {
        return nombre + " " + apPaterno + " " + apMaterno;
    }

    public String getNombre()
    {
        return nombre;
    }

    public void setNombre(String nombre)
    {
        this.nombre = nombre;
    }

    public String getApPaterno()
    {
        return apPaterno;
    }

    public void setApPaterno(String apPaterno)
    {
        this.apPaterno = apPaterno;
    }

    public String getApMaterno()
    {
        return apMaterno;
    }

    public void setApMaterno(String apMaterno)
    {
        this.apMaterno = apMaterno;
    }

    public ItemCatalogo getSexo()
    {
        return sexo;
    }

    public void setSexo(ItemCatalogo sexo)
    {
        this.sexo = sexo;
    }

    public Date getFechaNacimiento()
    {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(Date fechaNacimiento)
    {
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getNoControl()
    {
        return noControl;
    }

    public void setNoControl(String noControl)
    {
        this.noControl = noControl;
    }

    public String getCorreo()
    {
        return correo;
    }

    public void setCorreo(String correo)
    {
        this.correo = correo;
    }

    public ItemCatalogo getCarrera()
    {
        return carrera;
    }

    public void setCarrera(ItemCatalogo carrera)
    {
        this.carrera = carrera;
    }

    public int getSemestre()
    {
        return semestre;
    }

    public void setSemestre(int semestre)
    {
        this.semestre = semestre;
    }

    public double getPromedio()
    {
        return promedio;
    }

    public void setPromedio(double promedio)
    {
        this.promedio = promedio;
    }

    public List<ItemCatalogo> getMaterias()
    {
        return materias;
    }

    public void setMaterias(List<ItemCatalogo> materias)
    {
        this.materias = materias;
    }

    public Domicilio getDomicilio()
    {
        return domicilio;
    }

    public void setDomicilio(Domicilio domicilio)
    {
        this.domicilio = domicilio;
    }
}
