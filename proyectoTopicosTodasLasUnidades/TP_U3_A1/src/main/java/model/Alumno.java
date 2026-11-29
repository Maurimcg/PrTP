package model;

import java.util.Date;
import java.util.List;

public class Alumno
{   
    private String estado = "";
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public String getNombreCompleto() { return nombre + " " + apPaterno + " " + apMaterno; }
    private String nombre;
    private String apPaterno;
    private String apMaterno;
    private String sexo;
    private Date fechaNacimiento;
    private String noControl;
    private String correo;
    private String carrera;
    private int semestre;
    private double promedio;
    private List<String> materiasSeleccionadas;

    public Alumno(String nombre, String apPaterno, String apMaterno, String sexo, Date fechaNacimiento, String noControl, String correo, String carrera, int semestre, double promedio, List<String> materiasSeleccionadas)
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
        this.materiasSeleccionadas = materiasSeleccionadas;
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

    public String getSexo()
    {
        return sexo;
    }

    public void setSexo(String sexo)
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

    public String getCarrera()
    {
        return carrera;
    }

    public void setCarrera(String carrera)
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

    public List<String> getMateriasSeleccionadas()
    {
        return materiasSeleccionadas;
    }

    public void setMateriasSeleccionadas(List<String> materiasSeleccionadas)
    {
        this.materiasSeleccionadas = materiasSeleccionadas;
    }    

}
