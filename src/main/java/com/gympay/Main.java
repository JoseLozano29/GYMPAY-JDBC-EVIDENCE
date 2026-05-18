package com.gympay;

import com.gympay.config.DatabaseConfig;
import com.gympay.dao.ClienteDAO;
import com.gympay.dao.PlanDAO;
import com.gympay.model.Cliente;
import com.gympay.model.Plan;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Main {

    static ClienteDAO clienteDAO = new ClienteDAO();
    static PlanDAO planDAO = new PlanDAO();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        // Inicializar BD
        DatabaseConfig.getInstance();
        System.out.println("✓ Conexión a SQLite establecida y tablas creadas.\n");

        while (true) {
            System.out.println("╔══════════════════════════════════════════╗");
            System.out.println("║   MENÚ PRINCIPAL - GYMPAY (JDBC)         ║");
            System.out.println("╠══════════════════════════════════════════╣");
            System.out.println("║ 1. CRUD Completo Clientes (demo)         ║");
            System.out.println("║ 2. CRUD Completo Planes (demo)           ║");
            System.out.println("║ 3. Crear cliente                         ║");
            System.out.println("║ 4. Listar clientes                       ║");
            System.out.println("║ 5. Buscar cliente por ID                 ║");
            System.out.println("║ 6. Actualizar cliente                    ║");
            System.out.println("║ 7. Eliminar cliente                      ║");
            System.out.println("║ 8. Crear plan                            ║");
            System.out.println("║ 9. Listar planes                         ║");
            System.out.println("║ 10. Salir                                ║");
            System.out.println("╚══════════════════════════════════════════╝");
            System.out.print("Seleccione opción: ");
            int op = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            try {
                switch (op) {
                    case 1: crudClientesDemo(); break;
                    case 2: crudPlanesDemo(); break;
                    case 3: crearCliente(); break;
                    case 4: listarClientes(); break;
                    case 5: buscarClientePorId(); break;
                    case 6: actualizarCliente(); break;
                    case 7: eliminarCliente(); break;
                    case 8: crearPlan(); break;
                    case 9: listarPlanes(); break;
                    case 10: System.out.println("Saliendo..."); return;
                    default: System.out.println("Opción inválida");
                }
            } catch (SQLException e) {
                System.err.println("Error de base de datos: " + e.getMessage());
            }
        }
    }

    // DEMOS CRUD AUTOMÁTICAS
    static void crudClientesDemo() throws SQLException {
        System.out.println("\n═══ DEMOSTRACIÓN CRUD CLIENTES ═══");
        // CREATE
        Cliente nuevo = new Cliente();
        nuevo.setDni("12345678");
        nuevo.setName("Ana Martínez");
        nuevo.setEmail("ana@mail.com");
        nuevo = clienteDAO.create(nuevo);
        System.out.println("CREATE: " + nuevo);

        // READ
        Cliente leido = clienteDAO.findById(nuevo.getId());
        System.out.println("READ: " + leido);

        // UPDATE
        leido.setPhone("3001234567");
        clienteDAO.update(leido);
        System.out.println("UPDATE: Teléfono actualizado.");

        // READ ALL
        List<Cliente> todos = clienteDAO.findAll();
        System.out.println("READ ALL (" + todos.size() + " clientes):");
        todos.forEach(c -> System.out.println(" → " + c));

        // DELETE
        clienteDAO.delete(nuevo.getId());
        System.out.println("DELETE: Cliente eliminado.");
    }

    static void crudPlanesDemo() throws SQLException {
        System.out.println("\n═══ DEMOSTRACIÓN CRUD PLANES ═══");
        Plan p = new Plan();
        p.setName("Plan Básico");
        p.setPrice(29.99);
        p.setDurationDays(30);
        p = planDAO.create(p);
        System.out.println("CREATE: " + p);

        Plan leido = planDAO.findById(p.getId());
        System.out.println("READ: " + leido);

        leido.setPrice(24.99);
        planDAO.update(leido);
        System.out.println("UPDATE: Precio modificado.");

        List<Plan> todos = planDAO.findAll();
        System.out.println("READ ALL (" + todos.size() + " planes):");
        todos.forEach(pl -> System.out.println(" → " + pl));

        planDAO.delete(p.getId());
        System.out.println("DELETE: Plan eliminado.");
    }

    // OPERACIONES INTERACTIVAS (resumidas)
    static void crearCliente() throws SQLException {
        Cliente c = new Cliente();
        System.out.print("DNI: "); c.setDni(sc.nextLine());
        System.out.print("Nombre: "); c.setName(sc.nextLine());
        System.out.print("Email: "); c.setEmail(sc.nextLine());
        // validaciones
        if (!ClienteDAO.isValidDNI(c.getDni())) {
            System.out.println("❌ DNI inválido (solo dígitos, 6-12)."); return;
        }
        if (!ClienteDAO.isValidName(c.getName())) {
            System.out.println("❌ Nombre inválido (solo letras, mínimo 2)."); return;
        }
        if (clienteDAO.existsByDni(c.getDni(), null)) {
            System.out.println("❌ El DNI ya está registrado."); return;
        }
        c = clienteDAO.create(c);
        System.out.println("✓ Cliente creado: " + c);
    }

    static void listarClientes() throws SQLException {
        List<Cliente> lista = clienteDAO.findAll();
        System.out.println("Clientes (" + lista.size() + "):");
        lista.forEach(System.out::println);
    }

    static void buscarClientePorId() throws SQLException {
        System.out.print("ID: ");
        int id = sc.nextInt(); sc.nextLine();
        Cliente c = clienteDAO.findById(id);
        System.out.println(c != null ? c : "No encontrado.");
    }

    static void actualizarCliente() throws SQLException {
        System.out.print("ID del cliente: ");
        int id = sc.nextInt(); sc.nextLine();
        Cliente c = clienteDAO.findById(id);
        if (c == null) { System.out.println("No existe."); return; }
        System.out.print("Nuevo teléfono: "); c.setPhone(sc.nextLine());
        clienteDAO.update(c);
        System.out.println("✓ Actualizado.");
    }

    static void eliminarCliente() throws SQLException {
        System.out.print("ID del cliente a eliminar: ");
        int id = sc.nextInt(); sc.nextLine();
        if (clienteDAO.delete(id))
            System.out.println("✓ Eliminado.");
        else
            System.out.println("No se encontró el cliente.");
    }

    static void crearPlan() throws SQLException {
        Plan p = new Plan();
        System.out.print("Nombre: "); p.setName(sc.nextLine());
        System.out.print("Precio: "); p.setPrice(sc.nextDouble());
        System.out.print("Duración (días): "); p.setDurationDays(sc.nextInt());
        sc.nextLine();
        if (p.getPrice() <= 0 || p.getDurationDays() <= 0 || p.getName().isEmpty()) {
            System.out.println("❌ Datos inválidos."); return;
        }
        p = planDAO.create(p);
        System.out.println("✓ Plan creado: " + p);
    }

    static void listarPlanes() throws SQLException {
        List<Plan> lista = planDAO.findAll();
        System.out.println("Planes (" + lista.size() + "):");
        lista.forEach(System.out::println);
    }
}