package modelo.dao;

import java.util.List;
import modelo.entities.Empleado;
import modelo.entities.EmpleadoEnProyecto;

public interface EmpleadosEnProyectoDao {

	List<Empleado> empleadosByProyecto(String codigoProyecto);
	int asignarEmpleadosAProyecto(List<EmpleadoEnProyecto> empleados);
	int horasAsignadasAProyecto(String codigoProyecto);
	double costeActualDeEmpleadosEnProyecto(String codigoProyecto);
}
