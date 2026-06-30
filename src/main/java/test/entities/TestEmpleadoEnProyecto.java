package test.entities;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import modelo.entities.EmpleadoEnProyecto;
import modelo.util.My8JPAConnection;

public class TestEmpleadoEnProyecto {
	
	private static My8JPAConnection conexion = new My8JPAConnection();
	private static EntityManager em = conexion.getEntityManager();

	public static void main(String[] args) {
		try {
			todosEmpleadosEnProyecto();
			// unEmpleadoEnProyecto(2);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private static void todosEmpleadosEnProyecto() {
		
		Query query = em.createQuery("SELECT ep FROM EmpleadoEnProyecto ep");
		@SuppressWarnings("unchecked")
		List<EmpleadoEnProyecto> empleadosEnProyectos = query.getResultList();
		
		for (EmpleadoEnProyecto el : empleadosEnProyectos) {
			System.out.println(el.getEmpleado().getNombre() + 
					" " + el.getEmpleado().getApellidos() + 
					" - " + el.getProyecto().getId_proyecto() + 
					" - " + el.getProyecto().getDescripcion());
		}
		
		em.close();
		conexion.close();

	}
	
	private static void unEmpleadoEnProyecto(int num_orden) {
		
		EmpleadoEnProyecto empProy = em.find(EmpleadoEnProyecto.class, num_orden);
		System.out.println(empProy.getEmpleado().getNombre() + 
				" " + empProy.getEmpleado().getApellidos() + 
				" - " + empProy.getProyecto().getId_proyecto() + 
				" - " + empProy.getProyecto().getDescripcion());
		
		em.close();
		conexion.close();
		
	}
}
