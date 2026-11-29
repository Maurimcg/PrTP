package controller;

import java.util.ArrayList;
import java.util.List;
import model.Alumno;

public class AlumnoController
{

    private List<Alumno> alumnos = new ArrayList<>();
//------------------------------------------------------------------------------    

    public int agregaAlumno(Alumno alumno)
    {
        for (Alumno objAlumno : alumnos)
        {
            if (objAlumno.getNoControl().equals(alumno.getNoControl()))
            {
                return 1;
            }
            if (objAlumno.getCorreo().equalsIgnoreCase(alumno.getCorreo()))
            {
                return 2;
            }
        }
        alumnos.add(alumno);
        return 0;
    }
//------------------------------------------------------------------------------    

    public List<Alumno> consultaAlumnos()
    {
        return alumnos;
    }
//------------------------------------------------------------------------------    

    public List<Alumno> consultaPorNumControlONombre(String busqueda)
    {
        List<Alumno> alumnosCoinciden = new ArrayList<>();
        for (Alumno objAlumno : alumnos)
        {
            if (objAlumno.getNoControl().equals(busqueda))
            {
                alumnosCoinciden.add(objAlumno);
                return alumnosCoinciden;
            }
            if (objAlumno.getNombre().equalsIgnoreCase(busqueda))
            {
                alumnosCoinciden.add(objAlumno);
            }
        }
        return alumnosCoinciden;
    }
//------------------------------------------------------------------------------    

//    public Alumno consultaPorNumControlONombre(String busqueda)
//    {
//        for (Alumno objAlumno : alumnos)
//        {
//            if (objAlumno.getNoControl().equals(busqueda))
//            {
//                return objAlumno;
//            }
//            if (objAlumno.getNombre().equalsIgnoreCase(busqueda))
//            {
//                return objAlumno;
//            }
//        }
//        return null;
//    }
//------------------------------------------------------------------------------    
    public boolean actualizaAlumno(Alumno alumno)
    {
        for (Alumno otroAlumno : alumnos)
        {
            boolean esOtroAlumno = !otroAlumno.getNoControl().equals(alumno.getNoControl());
            boolean correoDuplicado = otroAlumno.getCorreo().equalsIgnoreCase(alumno.getCorreo());
            if (esOtroAlumno && correoDuplicado)
            {
                return false;
            }
        }
        for (int i = 0; i < alumnos.size(); i++)
        {
            if (alumnos.get(i).getNoControl().equals(
                    alumno.getNoControl()))
            {
                alumnos.set(i, alumno);
                return true;
            }
        }
        return false;
    }

//------------------------------------------------------------------------------    
    public boolean eliminaAlumno(Alumno alumnoEliminado)
    {
        for (int i = 0; i < alumnos.size(); i++)
        {
            if (alumnos.get(i).getNoControl().equals(alumnoEliminado.getNoControl()))
            {
                alumnos.remove(i);
                return true;
            }
        }
        return false;
    }
}
