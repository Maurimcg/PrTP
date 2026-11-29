package controller;

import database.AlumnoDAO;
import exception.AppException;
import java.util.List;
import model.Alumno;
import model.AlumnoResumen;
import model.ItemCatalogo;

public class AlumnoController
{

    private final AlumnoDAO alumnoDao = new AlumnoDAO();
//------------------------------------------------------------------------------

    public int agregarAlumno(Alumno alumno) throws AppException
    {
        return alumnoDao.agregarAlumno(alumno);
    }
//------------------------------------------------------------------------------

    public List<AlumnoResumen> consultarAlumnos() throws AppException
    {
        return alumnoDao.consultarAlumnos();
    }
//------------------------------------------------------------------------------

    public Alumno consultarPorNoControl(String noControl) throws AppException
    {
        return alumnoDao.consultarPorNoControl(noControl);
    }
//------------------------------------------------------------------------------

    public List<ItemCatalogo> consultarMaterias(String noControl) throws AppException
    {
        return alumnoDao.consultarMaterias(noControl);
    }
//------------------------------------------------------------------------------

    public boolean actualizarAlumno(Alumno alumno) throws AppException
    {
        return alumnoDao.actualizarAlumno(alumno);
    }
//------------------------------------------------------------------------------

    public boolean eliminarAlumno(String noControl) throws AppException
    {
        return alumnoDao.eliminarAlumno(noControl);
    }
}
