package model;

/**
 * Datos de un alumno para la tabla de consulta. Son de solo lectura; el
 * detalle completo (materias, domicilio) se consulta aparte con Alumno.
 */
public class AlumnoResumen
{

    private final String noControl;
    private final String nombre;
    private final String apPaterno;
    private final String apMaterno;
    private final String carrera;
    private final int semestre;
    private final double promedio;
    private final String correo;
    private final String sexo;
    private final String estado;

    public AlumnoResumen(String noControl, String nombre, String apPaterno, String apMaterno, String carrera, int semestre, double promedio, String correo, String sexo, String estado)
    {
        this.noControl = noControl;
        this.nombre = nombre;
        this.apPaterno = apPaterno;
        this.apMaterno = apMaterno;
        this.carrera = carrera;
        this.semestre = semestre;
        this.promedio = promedio;
        this.correo = correo;
        this.sexo = sexo;
        this.estado = estado;
    }

    public String getNombreCompleto()
    {
        return nombre + " " + apPaterno + " " + apMaterno;
    }

    public String getNoControl()
    {
        return noControl;
    }

    public String getNombre()
    {
        return nombre;
    }

    public String getApPaterno()
    {
        return apPaterno;
    }

    public String getApMaterno()
    {
        return apMaterno;
    }

    public String getCarrera()
    {
        return carrera;
    }

    public int getSemestre()
    {
        return semestre;
    }

    public double getPromedio()
    {
        return promedio;
    }

    public String getCorreo()
    {
        return correo;
    }

    public String getSexo()
    {
        return sexo;
    }

    public String getEstado()
    {
        return estado;
    }
}
