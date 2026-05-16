package Reto_4;

import java.util.Scanner;

public class Reto_4 {

public static void main(String[] args) {
        ServicioTareas servicio = new ServicioTareas();
        Scanner teclado = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n--- CONTROL DE TAREAS ACADÉMICAS ---");
            System.out.println("1. Registrar nueva tarea");
            System.out.println("2. Buscar tarea por código");
            System.out.println("3. Ordenar tareas por prioridad");
            System.out.println("4. Marcar tarea como completada");
            System.out.println("5. Mostrar la última tarea completada");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = teclado.nextInt();
            teclado.nextLine(); // Limpiar el buffer de lectura

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese el código de la tarea: ");
                    String codigo = teclado.nextLine();
                    System.out.print("Ingrese la descripción de la tarea: ");
                    String descripcion = teclado.nextLine();
                    System.out.print("Ingrese el nivel de prioridad (1=Alta, 2=Media, 3=Baja): ");
                    int prioridad = teclado.nextInt();
                    
                    servicio.registrarTarea(codigo, descripcion, prioridad);
                    break;

                case 2:
                    System.out.print("Ingrese el código a buscar: ");
                    String codigoBuscar = teclado.nextLine();
                    servicio.buscarTareaPorCodigo(codigoBuscar);
                    break;

                case 3:
                    servicio.ordenarTareasPorPrioridad();
                    break;

                case 4:
                    System.out.print("Ingrese el código de la tarea finalizada: ");
                    String codigoCompletar = teclado.nextLine();
                    servicio.completarTarea(codigoCompletar);
                    break;

                case 5:
                    servicio.mostrarUltimaCompletada();
                    break;

                case 6:
                    System.out.println("Saliendo del organizador de tareas...");
                    break;

                default:
                    System.out.println("Opción no válida. Por favor, intente de nuevo.");
            }
        } while (opcion != 6);

        teclado.close();
    }
}