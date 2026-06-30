package principales;

import java.util.List;
import java.util.Scanner;

import modelo.dao.ClienteDao;
import modelo.dao.ClienteDaoImplMy8Jpa;
import modelo.entities.Cliente;

public class GestionClientes {

    public static void main(String[] args) {

        ClienteDao dao = new ClienteDaoImplMy8Jpa();
        Scanner sc = new Scanner(System.in);

        int opcion;

        do {
            System.out.println("\n===== GESTIÓN CLIENTES =====");
            System.out.println("1. Insertar cliente");
            System.out.println("2. Buscar cliente");
            System.out.println("3. Actualizar cliente");
            System.out.println("4. Eliminar cliente");
            System.out.println("5. Listar todos");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            switch (opcion) {

                case 1:
                    Cliente c = new Cliente();

                    System.out.print("CIF: ");
                    c.setCif(sc.nextLine());

                    System.out.print("Nombre: ");
                    c.setNombre(sc.nextLine());

                    System.out.print("Apellidos: ");
                    c.setApellidos(sc.nextLine());

                    System.out.print("Domicilio: ");
                    c.setDomicilio(sc.nextLine());

                    System.out.print("Número empleados: ");
                    c.setNumero_empleados(sc.nextInt());

                    System.out.print("Facturación anual: ");
                    c.setFacturacion_anual(sc.nextDouble());
                    sc.nextLine();

                    dao.insertar(c);
                    System.out.println("Cliente insertado.");
                    break;

                case 2:
                    System.out.print("CIF: ");
                    String cifBuscar = sc.nextLine();

                    Cliente buscado = dao.buscar(cifBuscar);

                    if (buscado != null) {
                        System.out.println(buscado);
                    } else {
                        System.out.println("Cliente no encontrado.");
                    }
                    break;

                case 3:
                    System.out.print("CIF del cliente a actualizar: ");
                    String cifUpdate = sc.nextLine();

                    Cliente existente = dao.buscar(cifUpdate);

                    if (existente != null) {

                        System.out.print("Nuevo nombre: ");
                        existente.setNombre(sc.nextLine());

                        System.out.print("Nuevos apellidos: ");
                        existente.setApellidos(sc.nextLine());

                        System.out.print("Nuevo domicilio: ");
                        existente.setDomicilio(sc.nextLine());

                        System.out.print("Nuevo número empleados: ");
                        existente.setNumero_empleados(sc.nextInt());

                        System.out.print("Nueva facturación: ");
                        existente.setFacturacion_anual(sc.nextDouble());
                        sc.nextLine();

                        dao.actualizar(existente);

                        System.out.println("Cliente actualizado.");

                    } else {
                        System.out.println("Cliente no encontrado.");
                    }
                    break;

                case 4:
                    System.out.print("CIF a eliminar: ");
                    String cifDelete = sc.nextLine();

                    dao.eliminar(cifDelete);

                    System.out.println("Cliente eliminado (si existía).");
                    break;

                case 5:
                    List<Cliente> lista = dao.findAll();

                    for (Cliente cli : lista) {
                        System.out.println(cli);
                    }
                    break;

                case 0:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 0);

        sc.close();
    }
}