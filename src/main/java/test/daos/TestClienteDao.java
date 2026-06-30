package test.daos;

import java.util.List;

import modelo.dao.ClienteDao;
import modelo.dao.ClienteDaoImplMy8Jpa;
import modelo.entities.Cliente;

public class TestClienteDao {

    public static void main(String[] args) {

        ClienteDao dao = new ClienteDaoImplMy8Jpa();

        // INSERTAR
        System.out.println("=== INSERTAR ===");
        Cliente c = new Cliente();
        c.setCif("X123");
        c.setNombre("Prueba");
        c.setApellidos("Test");
        c.setDomicilio("Madrid");
        c.setNumero_empleados(5);
        c.setFacturacion_anual(1000);

        dao.insertar(c);

        // BUSCAR
        System.out.println("\n=== BUSCAR ===");
        Cliente buscado = dao.buscar("X123");

        if (buscado != null) {
            System.out.println(buscado);
        } else {
            System.out.println("No encontrado");
        }

        // ACTUALIZAR
        System.out.println("\n=== ACTUALIZAR ===");
        if (buscado != null) {
            buscado.setNombre("Actualizado");
            buscado.setFacturacion_anual(2000);
            dao.actualizar(buscado);

            System.out.println("Después de actualizar:");
            System.out.println(dao.buscar("X123"));
        }

        // LISTAR TODOS
        System.out.println("\n=== LISTAR TODOS ===");
        List<Cliente> lista = dao.findAll();

        for (Cliente cli : lista) {
            System.out.println(cli);
        }

        // ELIMINAR
        System.out.println("\n=== ELIMINAR ===");
        dao.eliminar("X123");

        Cliente eliminado = dao.buscar("X123");

        if (eliminado == null) {
            System.out.println("Cliente eliminado correctamente");
        } else {
            System.out.println("No se ha eliminado");
        }
    }
}