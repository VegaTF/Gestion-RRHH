package test.entities;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import modelo.entities.Proyecto;
import modelo.util.My8JPAConnection;

public class TestProyecto {
	private static My8JPAConnection conexion = new My8JPAConnection();
	private static EntityManager em = conexion.getEntityManager();

	public static void main(String[] args) {
		try {
			// todosProyectos();
			unProyecto("FOR2021001");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private static void todosProyectos() {
		
		Query query = em.createQuery("SELECT p FROM Proyecto p");
		@SuppressWarnings("unchecked")
		List<Proyecto> Proyectos = query.getResultList();
		
		for (Proyecto el : Proyectos) {
			System.out.println(el);
		}
		
		em.close();
		conexion.close();

	}
	
	private static void unProyecto(String id_proyecto) {
		
		Proyecto Proyecto = em.find(Proyecto.class, id_proyecto);
		System.out.println(Proyecto.getId_proyecto() + 
				" | " + Proyecto.getDescripcion() +
				" | Estado: " + Proyecto.getEstado());
		
		em.close();
		conexion.close();
		
	}
}
