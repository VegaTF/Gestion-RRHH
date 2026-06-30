package test.entities;

import java.util.List;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import modelo.entities.Empleado;
import modelo.util.My8JPAConnection;

public class TestEmpleado {
	private static My8JPAConnection conexion = new My8JPAConnection();
	private static EntityManager em = conexion.getEntityManager();

	public static void main(String[] args) {
		try {
			todosEmpleados();
			//unEmpleado(114);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private static void todosEmpleados() {
		
		Query query = em.createQuery("SELECT e FROM Empleado e");
		@SuppressWarnings("unchecked")
		List<Empleado> empleados = query.getResultList();
		
		for (Empleado el : empleados) {
			System.out.println(el);
		}
		
		em.close();
		conexion.close();

	}
	
	private static void unEmpleado(int id_empl) {
		
		Empleado empleado = em.find(Empleado.class, id_empl);
		System.out.println(empleado.getNombre() + 
				" " + empleado.getApellidos() + 
				" - " + empleado.getDepartamento().getNombre() + 
				" - " + empleado.getDepartamento().getDireccion());
		
		em.close();
		conexion.close();
		
	}
}
