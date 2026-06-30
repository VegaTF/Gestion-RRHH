package test.entities;

import java.time.LocalDate;

import modelo.entities.EmpleadoEnProyecto;
import modelo.entities.Empleado;
import modelo.entities.Proyecto;

public class TestProyectoEntity {

	public static void main(String[] args) {

		// Crear proyecto de prueba
		Proyecto p = new Proyecto();
		p.setId_proyecto("TEST-01");
		p.setDescripcion("Proyecto de prueba");
		p.setVenta_previsto(100000.0);
		p.setCoste_previsto(70000.0);
		p.setCoste_real(75000.0);
		p.setFecha_fin_previsto(LocalDate.of(2024, 6, 30));
		p.setFecha_fin_real(LocalDate.of(2024, 7, 15));

		System.out.println("=== MÉTODOS DE NEGOCIO - Proyecto ===");
		System.out.printf("Margen previsto:          %.2f €%n", p.margenPrevisto());
		System.out.printf("%% Margen previsto:        %.2f %%%n", p.procentageMargenPrevisto());
		System.out.printf("Margen real:              %.2f €%n", p.margenReal());
		System.out.printf("%% Margen real:            %.2f %%%n", p.porcentajeMargenReal());
		System.out.printf("Diferencia gastos:        %.2f €%n", p.diferenciaGastos());
		System.out.printf("Diferencia días fin:      %d días%n", p.diferenciaDiasFinPrevistoReal());

		// Caso división por cero: venta_previsto = 0
		System.out.println("\n=== CASO LÍMITE: venta_previsto = 0 ===");
		Proyecto p2 = new Proyecto();
		p2.setVenta_previsto(0);
		p2.setCoste_previsto(5000);
		p2.setCoste_real(6000);
		System.out.printf("%% Margen previsto (sin venta): %.2f %%%n", p2.procentageMargenPrevisto());
		System.out.printf("%% Margen real (sin venta):     %.2f %%%n", p2.porcentajeMargenReal());

		// Caso fechas null
		System.out.println("\n=== CASO LÍMITE: fechas nulas ===");
		Proyecto p3 = new Proyecto();
		System.out.println("Diferencia días (fechas null): " + p3.diferenciaDiasFinPrevistoReal());

		// EmpleadoEnProyecto: costeHorasAsignadas
		System.out.println("\n=== MÉTODOS DE NEGOCIO - EmpleadoEnProyecto ===");
		Empleado empleado = new Empleado();
		empleado.setId_empleado(1);
		empleado.setNombre("Ana");
		empleado.setApellidos("García");
		empleado.setSalario(30.0);

		EmpleadoEnProyecto eep = new EmpleadoEnProyecto();
		eep.setNumero_orden(1);
		eep.setHoras_asignadas(160);
		eep.setEmpleado(empleado);
		eep.setProyecto(p);

		System.out.printf("Coste horas asignadas: %.2f €%n", eep.costeHorasAsignadas());
		System.out.printf("Margen previsto (via proyecto): %.2f €%n", eep.margenPrevisto());
		System.out.printf("Diferencia gastos (via proyecto): %.2f €%n", eep.diferenciaGastos());

		// Caso empleado null
		System.out.println("\n=== CASO LÍMITE: empleado null ===");
		EmpleadoEnProyecto eep2 = new EmpleadoEnProyecto();
		eep2.setHoras_asignadas(100);
		System.out.println("Coste sin empleado: " + eep2.costeHorasAsignadas());
	}
}
