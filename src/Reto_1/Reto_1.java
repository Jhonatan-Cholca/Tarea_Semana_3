package Reto_1;

import java.util.Scanner;

public class Reto_1 {

public static void main(String[] args) {
        // Instanciamos el módulo de funciones
        ServiciosClinica servicio = new ServiciosClinica();
        Scanner teclado = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n--- SISTEMA DE GESTIÓN DE TURNOS ---");
            System.out.println("1. Registrar paciente");
            System.out.println("2. Atender al siguiente paciente");
            System.out.println("3. Mostrar pacientes en espera");
            System.out.println("4. Buscar paciente por cédula");
            System.out.println("5. Ordenar pacientes por nombre (Alfabéticamente)");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = teclado.nextInt();
            teclado.nextLine(); // Limpiar buffer

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese el nombre del paciente: ");
                    String nombre = teclado.nextLine();
                    System.out.print("Ingrese la cédula: ");
                    String cedula = teclado.nextLine();
                    System.out.print("Ingrese el tipo de consulta: ");
                    String consulta = teclado.nextLine();
                    
                    // Llamamos a la función del módulo servicio
                    servicio.registrarPaciente(nombre, cedula, consulta);
                    break;

                case 2:
                    servicio.atenderPaciente();
                    break;

                case 3:
                    servicio.mostrarPacientes();
                    break;

                case 4:
                    System.out.print("Ingrese la cédula a buscar: ");
                    String cedulaBuscar = teclado.nextLine();
                    servicio.buscarPacientePorCedula(cedulaBuscar);
                    break;

                case 5:
                    servicio.ordenarPacientesPorNombre();
                    break;

                case 6:
                    System.out.println("Saliendo del sistema clínico...");
                    break;

                default:
                    System.out.println("Opción inválida. Intente de nuevo.");
            }
        } while (opcion != 6);

        teclado.close();
    }
 
}
