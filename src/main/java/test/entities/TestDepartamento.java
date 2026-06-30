package test.entities;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import modelo.entities.Departamento;
import modelo.util.My8JPAConnection;

public class TestDepartamento {
		
	private static My8JPAConnection conexion = new My8JPAConnection();
	private static EntityManager em = conexion.getEntityManager();

	public static void main(String[] args) {
		try {
			//todosDepartamentos();
			unDepartamento(10);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private static void todosDepartamentos() {
		
		Query query = em.createQuery("SELECT d FROM Departamento d");
		@SuppressWarnings("unchecked")
		List<Departamento> departamentos = query.getResultList();
		
		for (Departamento el : departamentos) {
			System.out.println(el.getNombre() + " | " + el.getDireccion());
		}
		
		em.close();
		conexion.close();

	}
	
	private static void unDepartamento(int id) {
		
		Departamento departamento = em.find(Departamento.class, id);
		System.out.println(departamento.getNombre());
		
		em.close();
		conexion.close();
		
	}
		
}
