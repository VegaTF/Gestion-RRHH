package test.daos;

import java.util.List;

import modelo.dao.DepartamentoDaoImplMy8Jpa;
import modelo.dao.EmpleadoDao;
import modelo.dao.EmpleadoDaoImplMy8Jpa;
import modelo.entities.Departamento;
import modelo.entities.Empleado;

public class TestEmpleadoDao {

	public static void main(String[] args) {
		
		EmpleadoDao empleadodao = new EmpleadoDaoImplMy8Jpa();
		
		// PRUEBA DE LOS METODOS CRUD // 

        // INSERTAR
        /*System.out.println("=== INSERTAR ===");
        Empleado empleado = new Empleado();
        empleado.setId_empleado(200);
        empleado.setNombre("Belen");
        empleado.setApellidos("Ramos Risco");
        empleado.setGenero('M');
        empleado.setEmail("belenrr@gmail.com");
        empleado.setPassword("Belen");
        empleado.setSalario(7800);
        empleado.setFecha_ingreso(java.time.LocalDate.of(2025, 10, 7));
        empleado.setId_perfil(3);

        DepartamentoDaoImplMy8Jpa depDao = new DepartamentoDaoImplMy8Jpa();
        Departamento depar = depDao.buscar(20);
        empleado.setDepartamento(depar);

        empleadodao.insertar(empleado);
        System.out.println("Empleado insertado: " + empleado.nombreCompleto());

    }*/

	// INSERTAR - ya probado y funcionando -> Si quieres probar el metodo inserta otro empleado (nuevos valores). El mismo empleado lanzará una excepción. 
	
		
		//BUSCAR
		System.out.println("\n === BUSCAR ===");
		Empleado empleadobuscado = empleadodao.buscar(200); // No tiene sentido hacer new Empleado porque le estaríamos asignando un id 0, lo logico es coger un empleado existente en la BD (dao).
		empleadobuscado.setId_empleado(empleadobuscado.getId_empleado());
		
		if (empleadobuscado != null) {
			System.out.println("Empleado encontrado " + empleadobuscado.nombreCompleto());
		}
		
		else {
			System.out.println("No se ha encontrado el empleado");
		}

	
		//ACTUALIZAR 
		System.out.println("\n ===ACTUALIZAR===");
		if (empleadobuscado != null) {
			empleadobuscado.setNombre("Actualizado");
			empleadodao.actualizar(empleadobuscado);
			System.out.println("Empleado actualizado " + empleadobuscado.nombreCompleto());
		}

		
		//ELIMINAR 
		System.out.println("\n ===ELIMINAR===");
		if (empleadobuscado != null) {
			empleadodao.eliminar(200);
			System.out.println("Empleado eliminado con ID " + empleadobuscado.getId_empleado());
		}
		
		
		//FINDALL 
		System.out.println("\n ===LISTAR TODOS===");
		List<Empleado> lista = empleadodao.findAll();
		
		for (Empleado empleado : lista) {
			System.out.println(empleado);
		}
		
		
		// PRUEBA DE 	//
		// METODOS PROPIOS DE LA CLASE 
		// EMPLEADO //
		
		System.out.println("\n ===METODOS PROPIOS===");
		Empleado emp = empleadodao.buscar(100);
		
		System.out.println("Nombre completo del empleado: " + emp.nombreCompleto());
		System.out.println("Género del empleado: " + emp.literalGenero());
		System.out.println("Salario de 6 meses del empleado: " + emp.salarioMensual(6));
		
		
		
		
		// METODOS EMPLEMENTADOS 
		// DEL DAO // 
		
		// ENCONTRAR EMPLEADO POR DEPARTAMENTO
		List<Empleado> lista1 = empleadodao.empleadosByDepartamento(100);
		
		for (Empleado empleado : lista1) {
			System.out.println(empleado);
		}
		
		
		// ENCONTRAR EMPLEADO POR GENERO 
		List<Empleado> lista2 = empleadodao.empleadosByGenero('M');
		
		for (Empleado empleado : lista2) {
			System.out.println(empleado);
		}
		
		// ENCONTRAR EMPLEADO POR APELLIDOS 
		List<Empleado> lista3 = empleadodao.empleadosByApellido("Diaz");
		
		for (Empleado empleado : lista3) {
			System.out.println(empleado);
		}
		
		
		// SALARIO TOTAL
		double total = empleadodao.salarioTotal();
		System.out.println("Salario total: " + total);
		
		
		// SALARIO TOTAL POR IDDEPAR. 
		double salarioTotal = empleadodao.salarioTotal(100);
		System.out.println("Salario total de los empleados del departamento: " + salarioTotal);
		
	}
	
}


