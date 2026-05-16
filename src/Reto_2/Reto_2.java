package Reto_2;

import java.util.Scanner;

public class Reto_2 {

public static void main(String[] args) {
        ServicioHistorial servicio = new ServicioHistorial();
        Scanner teclado = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n--- SIMULADOR DE HISTORIAL WEB ---");
            System.out.println("1. Visitar una nueva página");
            System.out.println("2. Volver a la página anterior (Atrás)");
            System.out.println("3. Mostrar historial actual");
            System.out.println("4. Buscar página en el historial");
            System.out.println("5. Mostrar reporte ordenado alfabéticamente");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = teclado.nextInt();
            teclado.nextLine(); 

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese la URL de la página a visitar: ");
                    String url = teclado.nextLine();
                    servicio.visitarPagina(url);
                    break;

                case 2:
                    servicio.volverPaginaAnterior();
                    break;

                case 3:
                    servicio.mostrarHistorial();
                    break;

                case 4:
                    System.out.print("Ingrese la URL de la página a buscar: ");
                    String urlBuscar = teclado.nextLine();
                    servicio.buscarPagina(urlBuscar);
                    break;

                case 5:
                    servicio.mostrarReporteOrdenado();
                    break;

                case 6:
                    System.out.println("Cerrando el navegador web...");
                    break;

                default:
                    System.out.println("Opción inválida. Intente de nuevo.");
            }
        } while (opcion != 6);

        teclado.close();
    }
}