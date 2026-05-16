package Reto_1;

import java.util.LinkedList;
import java.util.Queue;
import java.util.ArrayList;
import java.util.Collections;

public class ServiciosClinica {
    // Definimos la cola como un atributo del servicio
    private Queue<Paciente> colaPacientes = new LinkedList<>();

    // 1. Función para registrar un paciente
    public void registrarPaciente(String nombre, String cedula, String tipoConsulta) {
        Paciente nuevo = new Paciente(nombre, cedula, tipoConsulta);
        colaPacientes.add(nuevo);
        System.out.println("¡Paciente registrado con éxito!");
    }

    // 2. Función para atender al siguiente paciente
    public void atenderPaciente() {
        if (!colaPacientes.isEmpty()) {
            Paciente atendido = colaPacientes.poll(); // .poll() elimina y devuelve el primero
            System.out.println("Atendiendo a: " + atendido.getNombre());
        } else {
            System.out.println("No hay pacientes en la cola de espera.");
        }
    }

    // 3. Función para mostrar todos los pacientes en espera
    public void mostrarPacientes() {
        if (!colaPacientes.isEmpty()) {
            System.out.println("--- Pacientes en espera ---");
            for (Paciente p : colaPacientes) {
                System.out.println("Paciente -> Nombre: " + p.getNombre() + " | Cédula: " + p.getCedula() + " | Consulta: " + p.getTipoConsulta());
            }
        } else {
            System.out.println("La cola está vacía.");
        }
    }

    // 4. Función para buscar un paciente por cédula (Búsqueda Secuencial)
    public void buscarPacientePorCedula(String cedulaBuscar) {
        if (colaPacientes.isEmpty()) {
            System.out.println("La cola está vacía. No hay nada que buscar.");
            return;
        }

        boolean encontrado = false;
        for (Paciente p : colaPacientes) {
            if (p.getCedula().equals(cedulaBuscar)) {
                System.out.println("¡Paciente encontrado!");
                System.out.println("Nombre: " + p.getNombre() + " | Cédula: " + p.getCedula() + " | Consulta: " + p.getTipoConsulta());
                encontrado = true;
                break; // Frena el ciclo al encontrarlo
            }
        }

        if (!encontrado) {
            System.out.println("Paciente con cédula " + cedulaBuscar + " no encontrado.");
        }
    }

// 5. Función para ordenar los pacientes alfabéticamente por nombre
    public void ordenarPacientesPorNombre() {
        if (colaPacientes.size() < 2) {
            System.out.println("No hay suficientes pacientes para ordenar.");
            return;
        }

        // Pasamos a un ArrayList auxiliar para poder usar Collections.sort
        ArrayList<Paciente> listaAuxiliar = new ArrayList<>(colaPacientes);

        // Usamos Collections.sort con una lambda limpia
        Collections.sort(listaAuxiliar, (p1, p2) -> p1.getNombre().compareToIgnoreCase(p2.getNombre()));

        // Limpiamos la cola y reinsertamos en el nuevo orden alfabético
        colaPacientes.clear();
        colaPacientes.addAll(listaAuxiliar);

        System.out.println("¡Cola de espera ordenada alfabéticamente por nombre!");
    }
}


