package principales;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import modelo.dao.ClienteDao;
import modelo.dao.ClienteDaoImplMy8Jpa;
import modelo.dao.EmpleadosEnProyectoDao;
import modelo.dao.EmpleadosEnProyectoDaoImplMy8Jpa;
import modelo.dao.ProyectoDao;
import modelo.dao.ProyectoDaoImplMy8Jpa;
import modelo.entities.Cliente;
import modelo.entities.Empleado;
import modelo.entities.EmpleadoEnProyecto;
import modelo.entities.Producto;
import modelo.entities.Proyecto;
import modelo.entities.ProyectoConProductos;
import modelo.util.My8JPAConnection;

public class ImprimirGastos {

	public static void main(String[] args) {

		ProyectoDao proyectoDao = new ProyectoDaoImplMy8Jpa();
		EmpleadosEnProyectoDao empProyectoDao = new EmpleadosEnProyectoDaoImplMy8Jpa();
		ClienteDao clienteDao = new ClienteDaoImplMy8Jpa();

		// 1. Buscar un proyecto TERMINADO
		List<Proyecto> terminados = proyectoDao.proyectosByEstado("TERMINADO");
		Proyecto proyecto = null;

		if (!terminados.isEmpty()) {
			proyecto = terminados.get(0);
		} else {
			// 2. No existe ninguno: crear datos de prueba
			proyecto = crearDatosDePrueba(proyectoDao, empProyectoDao, clienteDao);
		}

		if (proyecto == null) {
			System.out.println("No se pudo obtener un proyecto TERMINADO.");
			return;
		}

		// 3. Cargar relaciones
		Cliente cliente = clienteDao.buscar(proyecto.getCif());
		List<EmpleadoEnProyecto> asignaciones = obtenerAsignaciones(proyecto.getId_proyecto());
		List<ProyectoConProductos> productos = proyectoDao.productosByProyecto(proyecto.getId_proyecto());

		// 4. Imprimir informe
		imprimirInforme(proyecto, cliente, asignaciones, productos);

		// 5. Calcular coste real y actualizar
		double costeEmpleados = calcularCosteEmpleados(asignaciones);
		double costeProductos = calcularCosteProductos(productos);
		double costeTotal = costeEmpleados + costeProductos;

		proyectoDao.actualizarCosteReal(proyecto.getId_proyecto(), costeTotal);
		System.out.println("--------------------------------------------------");
		System.out.printf("Coste real actualizado en BD: %.2f €%n", costeTotal);
	}

	private static void imprimirInforme(Proyecto proyecto, Cliente cliente,
			List<EmpleadoEnProyecto> asignaciones, List<ProyectoConProductos> productos) {

		System.out.println("==================================================");
		System.out.println("           INFORME DE GASTOS DEL PROYECTO         ");
		System.out.println("==================================================");

		// Datos del cliente
		System.out.println("\n--- CLIENTE ---");
		if (cliente != null) {
			System.out.println("Nombre:    " + cliente.getNombre() + " " + cliente.getApellidos());
			System.out.println("Domicilio: " + cliente.getDomicilio());
		} else {
			System.out.println("Cliente no encontrado (CIF: " + proyecto.getCif() + ")");
		}

		// Datos del proyecto
		System.out.println("\n--- PROYECTO ---");
		System.out.println("Código:         " + proyecto.getId_proyecto());
		System.out.println("Descripción:    " + proyecto.getDescripcion());
		System.out.println("Fecha inicio:   " + proyecto.getFecha_inicio());
		System.out.println("Fecha fin real: " + proyecto.getFecha_fin_real());

		// Empleados
		System.out.println("\n--- EMPLEADOS ---");
		System.out.printf("%-30s %10s %15s%n", "Nombre", "Horas", "Coste (€)");
		System.out.println("--------------------------------------------------");

		int totalHoras = 0;
		double totalCosteEmpleados = 0;

		for (EmpleadoEnProyecto eep : asignaciones) {
			Empleado emp = eep.getEmpleado();
			String nombreCompleto = (emp != null) ? emp.nombreCompleto() : "Desconocido";
			int horas = eep.getHoras_asignadas();
			double coste = eep.costeHorasAsignadas();

			System.out.printf("%-30s %10d %15.2f%n", nombreCompleto, horas, coste);
			totalHoras += horas;
			totalCosteEmpleados += coste;
		}

		System.out.println("--------------------------------------------------");
		System.out.printf("%-30s %10d %15.2f%n", "TOTAL", totalHoras, totalCosteEmpleados);

		// Productos
		System.out.println("\n--- PRODUCTOS ---");
		System.out.printf("%-30s %8s %12s %15s%n", "Descripción", "Cantidad", "P. Unitario", "Total (€)");
		System.out.println("--------------------------------------------------");

		double totalCosteProductos = 0;

		for (ProyectoConProductos pp : productos) {
			Producto prod = pp.getProducto();
			String desc = (prod != null) ? prod.getDescripcion() : "Desconocido";
			int cantidad = pp.getCantidad();
			double precioUnitario = pp.getPrecio_asignado();
			double lineaTotal = cantidad * precioUnitario;

			System.out.printf("%-30s %8d %12.2f %15.2f%n", desc, cantidad, precioUnitario, lineaTotal);
			totalCosteProductos += lineaTotal;
		}

		System.out.println("--------------------------------------------------");
		System.out.printf("%-51s %15.2f%n", "TOTAL PRODUCTOS", totalCosteProductos);

		// Resumen financiero
		double costeTotal = totalCosteEmpleados + totalCosteProductos;
		System.out.println("\n--- RESUMEN FINANCIERO ---");
		System.out.printf("Importe de venta:  %15.2f €%n", proyecto.getVenta_previsto());
		System.out.printf("Coste total:       %15.2f €%n", costeTotal);
		System.out.printf("Margen bruto:      %15.2f €%n", proyecto.getVenta_previsto() - costeTotal);
		System.out.println("==================================================");
	}

	private static double calcularCosteEmpleados(List<EmpleadoEnProyecto> asignaciones) {
		double total = 0;
		for (EmpleadoEnProyecto eep : asignaciones) {
			total += eep.costeHorasAsignadas();
		}
		return total;
	}

	private static double calcularCosteProductos(List<ProyectoConProductos> productos) {
		double total = 0;
		for (ProyectoConProductos pp : productos) {
			total += (double) pp.getCantidad() * pp.getPrecio_asignado();
		}
		return total;
	}

	private static List<EmpleadoEnProyecto> obtenerAsignaciones(String codigoProyecto) {
		// Reutilizamos la conexión compartida para obtener las asignaciones completas
		My8JPAConnection conexion = new My8JPAConnection();
		jakarta.persistence.EntityManager em = conexion.getEntityManager();
		List<EmpleadoEnProyecto> lista = new ArrayList<>();
		try {
			lista = em.createQuery(
					"SELECT eep FROM EmpleadoEnProyecto eep WHERE eep.proyecto.id_proyecto = :codigo",
					EmpleadoEnProyecto.class)
					.setParameter("codigo", codigoProyecto)
					.getResultList();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return lista;
	}

	private static Proyecto crearDatosDePrueba(ProyectoDao proyectoDao,
			EmpleadosEnProyectoDao empProyectoDao, ClienteDao clienteDao) {

		System.out.println("No existe proyecto TERMINADO. Creando datos de prueba...");
		My8JPAConnection conexion = new My8JPAConnection();
		jakarta.persistence.EntityManager em = conexion.getEntityManager();

		// Buscar o crear cliente
		Cliente cliente = clienteDao.buscar("B12345678");
		if (cliente == null) {
			cliente = new Cliente();
			cliente.setCif("B12345678");
			cliente.setNombre("Empresa");
			cliente.setApellidos("Ejemplo S.L.");
			cliente.setDomicilio("Calle Mayor 1, Madrid");
			cliente.setFacturacion_anual(500000);
			cliente.setNumero_empleados(50);
			clienteDao.insertar(cliente);
		}

		// Crear proyecto TERMINADO
		Proyecto proyecto = new Proyecto();
		proyecto.setId_proyecto("PROY-TEST-01");
		proyecto.setDescripcion("Proyecto de prueba para informe de gastos");
		proyecto.setCif(cliente.getCif());
		proyecto.setEstado("TERMINADO");
		proyecto.setJefe_proyecto(100);
		proyecto.setVenta_previsto(50000.0);
		proyecto.setCoste_previsto(35000.0);
		proyecto.setCoste_real(0.0);
		proyecto.setFecha_inicio(LocalDate.of(2024, 1, 10));
		proyecto.setFecha_fin_previsto(LocalDate.of(2024, 6, 30));
		proyecto.setFecha_fin_real(LocalDate.of(2024, 7, 15));
		proyectoDao.insertar(proyecto);

		// Buscar un empleado real para asignar
		Empleado empleado = em.find(Empleado.class, 100);
		if (empleado != null) {
			EmpleadoEnProyecto asignacion = new EmpleadoEnProyecto();
			asignacion.setNumero_orden(9001);
			asignacion.setFecha_incorporacion(LocalDate.of(2024, 1, 10));
			asignacion.setHoras_asignadas(200);
			asignacion.setEmpleado(empleado);
			asignacion.setProyecto(proyecto);

			List<EmpleadoEnProyecto> lista = new ArrayList<>();
			lista.add(asignacion);
			empProyectoDao.asignarEmpleadosAProyecto(lista);
		}

		// Buscar un producto real para asignar
		Producto producto = em.find(Producto.class, 1);
		if (producto != null) {
			ProyectoConProductos pp = new ProyectoConProductos();
			pp.setNum_orden(9001);
			pp.setProducto(producto);
			pp.setProyecto(proyecto);
			pp.setCantidad(5);
			pp.setPrecio_asignado((int) producto.getPrecio());

			try {
				em.getTransaction().begin();
				em.persist(pp);
				em.getTransaction().commit();
			} catch (Exception e) {
				em.getTransaction().rollback();
				e.printStackTrace();
			}
		}

		return proyectoDao.buscar("PROY-TEST-01");
	}
}
