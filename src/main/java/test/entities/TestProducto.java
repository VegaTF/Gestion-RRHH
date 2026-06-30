package test.entities;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import modelo.entities.Producto;
import modelo.util.My8JPAConnection;

public class TestProducto {
	
	private static My8JPAConnection conexion = new My8JPAConnection();
	private static EntityManager em = conexion.getEntityManager();

	public static void main(String[] args) {
		try {
			// todosProductos();
			unProducto(1);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private static void todosProductos() {
		
		Query query = em.createQuery("SELECT p FROM Producto p");
		@SuppressWarnings("unchecked")
		List<Producto> productos = query.getResultList();
		
		for (Producto el : productos) {
			System.out.println(el);
		}
		
		em.close();
		conexion.close();

	}
	
	private static void unProducto(int id_empl) {
		
		Producto producto = em.find(Producto.class, id_empl);
		System.out.println(producto.getDescripcion() + 
				" | Precio:  " + producto.getPrecio() + "€" +
				" | ID Familia " + producto.getId_familia());
		
		em.close();
		conexion.close();
		
	}
}
