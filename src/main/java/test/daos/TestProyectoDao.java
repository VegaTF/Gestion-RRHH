package test.daos;

import java.util.List;

import modelo.dao.ProyectoDao;
import modelo.dao.ProyectoDaoImplMy8Jpa;
import modelo.entities.Proyecto;

public class TestProyectoDao {

	public static void main(String[] args) {

		ProyectoDao proyectoDao = new ProyectoDaoImplMy8Jpa();

		// FINDALL
		System.out.println("=== LISTAR TODOS LOS PROYECTOS ===");
		List<Proyecto> todos = proyectoDao.findAll();
		for (Proyecto p : todos) {
			System.out.println(p);
		}

		// BUSCAR POR ESTADO
		System.out.println("\n=== PROYECTOS POR ESTADO: TERMINADO ===");
		List<Proyecto> terminados = proyectoDao.proyectosByEstado("TERMINADO");
		for (Proyecto p : terminados) {
			System.out.println(p);
		}

		// BUSCAR POR CLIENTE
		System.out.println("\n=== PROYECTOS POR CLIENTE ===");
		if (!todos.isEmpty()) {
			String cif = todos.get(0).getCif();
			List<Proyecto> porCliente = proyectoDao.proyectosByCliente(cif);
			System.out.println("Proyectos del cliente CIF=" + cif + ":");
			for (Proyecto p : porCliente) {
				System.out.println(p);
			}
		}

		// BUSCAR POR JEFE Y ESTADO
		System.out.println("\n=== PROYECTOS POR JEFE Y ESTADO ===");
		if (!todos.isEmpty()) {
			int jefe = todos.get(0).getJefe_proyecto();
			List<Proyecto> porJefe = proyectoDao.proyectosByJefeProyectoAndEstado(jefe, "TERMINADO");
			System.out.println("Proyectos con jefe=" + jefe + " y estado=TERMINADO:");
			for (Proyecto p : porJefe) {
				System.out.println(p);
			}
		}

		// IMPORTE VENTAS TERMINADOS
		System.out.println("\n=== IMPORTE VENTA PROYECTOS TERMINADOS ===");
		double ventas = proyectoDao.importesVentaProyectosTerminados();
		System.out.printf("Total ventas: %.2f €%n", ventas);

		// MARGEN BRUTO TERMINADOS
		System.out.println("\n=== MARGEN BRUTO PROYECTOS TERMINADOS ===");
		double margen = proyectoDao.margenBrutoProyectosTerminados();
		System.out.printf("Margen bruto: %.2f €%n", margen);

		// % MARGEN BRUTO TERMINADOS
		System.out.println("\n=== % MARGEN BRUTO PROYECTOS TERMINADOS ===");
		double pctMargen = proyectoDao.prorcentageMargenBrutoProyectosTerminados();
		System.out.printf("Porcentaje margen: %.2f %%%n", pctMargen);

		// DÍAS A TÉRMINO DE PROYECTO ACTIVO
		System.out.println("\n=== DÍAS A TÉRMINO DE PROYECTO ACTIVO ===");
		List<Proyecto> activos = proyectoDao.proyectosByEstado("EN_PROGRESO");
		if (!activos.isEmpty()) {
			String codigo = activos.get(0).getId_proyecto();
			int dias = proyectoDao.diasATerminoProyectoActivo(codigo);
			System.out.println("Días restantes para " + codigo + ": " + dias);
		} else {
			System.out.println("No hay proyectos activos.");
		}
	}
}
