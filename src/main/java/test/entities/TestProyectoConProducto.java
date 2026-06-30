package test.entities;

import java.util.List;

import modelo.entities.Producto;
import modelo.entities.Proyecto;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import modelo.entities.ProyectoConProductos;
import modelo.util.My8JPAConnection;

public class TestProyectoConProducto {

	private static My8JPAConnection conexion = new My8JPAConnection();
	private static EntityManager em = conexion.getEntityManager();

	public static void main(String[] args) {
		try {
			nuevoProyectoConProducto("FOR2020001", 1, 10);
			// todosProyectoConProducto();
			// unProyectoConProducto(1);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private static void nuevoProyectoConProducto(String id_proyecto, int id_producto ,int cantidad) {
		
		Integer maxOrden = em.createQuery("SELECT MAX(pcp.num_orden) FROM ProyectoConProductos pcp", Integer.class).getSingleResult();
		int numeroOrden = (maxOrden == null) ? 1 : maxOrden + 1; // Lo pongo con ternario, si es null, le pongo 1, sino le sumo 1 al maximo orden encontrado
		
		Proyecto proyecto = em.find(Proyecto.class, id_proyecto);
		Producto producto = em.find(Producto.class, id_producto);
		
		if (proyecto == null) {
			System.out.println("No se encontró el proyecto con ID: " + id_proyecto);
			return;
		}
		
		if (producto == null) {
			System.out.println("No se encontró el producto con ID: " + id_producto);
			return;
		}
		
		ProyectoConProductos proyConProd = new ProyectoConProductos();
		proyConProd.setNum_orden(numeroOrden);
		proyConProd.setProyecto(proyecto);
		proyConProd.setProducto(producto);
		proyConProd.setCantidad(cantidad);
		// Esto no debería ser int si no double o big decimal, pero así está en el documento y así lo dejo.
		proyConProd.setPrecio_asignado( (int) producto.getPrecio() * proyConProd.getCantidad());
		
		em.getTransaction().begin();
		em.persist(proyConProd);
		em.getTransaction().commit();
		
		System.out.println("Nuevo proyecto con producto añadido: " + proyConProd);
		
		em.close();
		conexion.close();
		
	}
	
	private static void todosProyectoConProducto() {
		
		Query query = em.createQuery("SELECT pcp FROM ProyectoConProductos pcp");
		@SuppressWarnings("unchecked")
		List<ProyectoConProductos> proyectoConProductos = query.getResultList();
		
		for (ProyectoConProductos el : proyectoConProductos) {
			System.out.println(el);
		}
		
		em.close();
		conexion.close();

	}
	
	private static void unProyectoConProducto(int num_orden) {
		
		ProyectoConProductos proyConProd = em.find(ProyectoConProductos.class, num_orden);
		System.out.println(proyConProd.getProyecto().getId_proyecto() + 
				" - " + proyConProd.getProyecto().getDescripcion());
		
		em.close();
		conexion.close();
		
	}
}
