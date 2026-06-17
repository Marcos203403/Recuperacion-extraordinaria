package ui;

import application.service.OrdenDeTrabajoService;
import infrastructure.factory.RepositoryFactory;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Configuramos la factoría para que use el entorno de MariaDB
        RepositoryFactory factory = RepositoryFactory.getFactory("MARIADB");

        // Inyectamos los repositorios reales (JDBC) en el servicio
        OrdenDeTrabajoService service = new OrdenDeTrabajoService(factory.getOrdenRepo(), factory.getVehiculoRepo());

        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n--- GESTION DE TALLER ---");
            System.out.println("1. Crear Orden de Trabajo");
            System.out.println("2. Listar Ordenes Pendientes");
            System.out.println("0. Salir");
            System.out.print("Elige una opcion: ");

            // Verificamos si hay un entero antes de leer para evitar errores
            if (sc.hasNextInt()) {
                opcion = sc.nextInt();
                sc.nextLine(); // Limpiamos el salto de linea
            } else {
                sc.nextLine();
                opcion = -1; // Opcion invalida
            }

            switch (opcion) {
                case 1 -> {
                    System.out.print("Introduce ID de Vehiculo: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Describe la averia: ");
                    String averia = sc.nextLine();

                    try {
                        service.crearOrden(id, averia);
                        System.out.println("Orden creada y guardada en base de datos.");
                    } catch (Exception e) {
                        // Si falla, imprimimos el error detallado para saber que ocurre
                        e.printStackTrace();
                    }
                }
                case 2 -> {
                    System.out.println("\n--- LISTADO PENDIENTES ---");
                    service.listarPendientes().forEach(System.out::println);
                }
            }
        } while (opcion != 0);

        sc.close();
        System.out.println("Programa cerrado.");
    }
}