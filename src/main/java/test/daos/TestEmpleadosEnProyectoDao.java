package test.daos;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import modelo.dao.EmpleadosEnProyectoDao;
import modelo.dao.EmpleadosEnProyectoDaoImplMy8Jpa;
import modelo.dao.ProyectoDao;
import modelo.dao.ProyectoDaoImplMy8Jpa;
import modelo.entities.Empleado;
import modelo.entities.EmpleadoEnProyecto;
import modelo.entities.Proyecto;
import modelo.util.My8JPAConnection;

public class TestEmpleadosEnProyectoDao {

	public static void main(String[] args) {

		EmpleadosEnProyectoDao empProyectoDao = new EmpleadosEnProyectoDaoImplMy8Jpa();
		ProyectoDao proyectoDao = new ProyectoDaoImplMy8Jpa();

		// Obtener un proyecto existente para las pruebas
		List<Proyecto> proyectos = proyectoDao.findAll();
		if (proyectos.isEmpty()) {
			System.out.println("No hay proyectos en la BD. Ejecuta TestProyectoDao primero.");
			return;
		}

		String codigoProyecto = proyectos.get(0).getId_proyecto();
		System.out.println("Usando proyecto: " + codigoProyecto);

		// EMPLEADOS POR PROYECTO
		System.out.println("\n=== EMPLEADOS EN PROYECTO " + codigoProyecto + " ===");
		List<Empleado> empleados = empProyectoDao.empleadosByProyecto(codigoProyecto);
		if (empleados.isEmpty()) {
			System.out.println("Sin empleados asignados.");
		}
		for (Empleado e : empleados) {
			System.out.println(e.nombreCompleto());
		}

		// HORAS ASIGNADAS
		System.out.println("\n=== HORAS ASIGNADAS AL PROYECTO ===");
		int horas = empProyectoDao.horasAsignadasAProyecto(codigoProyecto);
		System.out.println("Total horas: " + horas);

		// COSTE ACTUAL DE EMPLEADOS
		System.out.println("\n=== COSTE ACTUAL DE EMPLEADOS EN PROYECTO ===");
		double coste = empProyectoDao.costeActualDeEmpleadosEnProyecto(codigoProyecto);
		System.out.printf("Coste total empleados: %.2f €%n", coste);

		// ASIGNACIÓN EN LOTE (solo si hay empleados en la BD)
		System.out.println("\n=== ASIGNACIÓN EN LOTE ===");
		My8JPAConnection conexion = new My8JPAConnection();
		jakarta.persistence.EntityManager em = conexion.getEntityManager();

		Empleado emp = em.find(Empleado.class, 100);
		Proyecto proyecto = proyectos.get(0);

		if (emp != null) {
			EmpleadoEnProyecto nueva = new EmpleadoEnProyecto();
			nueva.setNumero_orden(8001);
			nueva.setFecha_incorporacion(LocalDate.now());
			nueva.setHoras_asignadas(50);
			nueva.setEmpleado(emp);
			nueva.setProyecto(proyecto);

			List<EmpleadoEnProyecto> lote = new ArrayList<>();
			lote.add(nueva);

			int insertados = empProyectoDao.asignarEmpleadosAProyecto(lote);
			System.out.println("Empleados insertados: " + insertados);

			// Verificar resultado
			int horasActualizadas = empProyectoDao.horasAsignadasAProyecto(codigoProyecto);
			System.out.println("Horas tras asignación: " + horasActualizadas);
		} else {
			System.out.println("Empleado ID=100 no encontrado. Omitiendo prueba de lote.");
		}
	}
}
