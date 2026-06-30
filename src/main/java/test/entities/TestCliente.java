package test.entities;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import modelo.entities.Cliente;
import modelo.util.My8JPAConnection;

public class TestCliente {
	
	private static My8JPAConnection conexion = new My8JPAConnection();
	private static EntityManager em = conexion.getEntityManager();

	public static void main(String[] args) {
		try {
			todosClientes();
			//unCliente("A11111112");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private static void todosClientes() {
		
		Query query = em.createQuery("SELECT c FROM Cliente c");
		@SuppressWarnings("unchecked")
		List<Cliente> clientes = query.getResultList();
		
		for (Cliente el : clientes) {
			System.out.println(el.getNombre() + " " + el.getApellidos());
		}
		
		em.close();
		conexion.close();

	}
	
	private static void unCliente(String cif) {
		
		Cliente cliente = em.find(Cliente.class, cif);
		System.out.println(cliente.getNombre() + " " + cliente.getApellidos());
		
		em.close();
		conexion.close();
		
	}

}
