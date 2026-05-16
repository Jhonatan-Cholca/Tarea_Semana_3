package Reto_4;

import java.util.ArrayList;
import java.util.Stack;
import java.util.Collections;

public class ServicioTareas {
    // Definimos la lista principal y la pila de completadas
    private ArrayList<Tarea> listaTareas = new ArrayList<>();
    private Stack<Tarea> pilaCompletadas = new Stack<>();

    // 1. Función para registrar una tarea en la lista
    public void registrarTarea(String codigo, String descripcion, int prioridad) {
        Tarea nueva = new Tarea(codigo, descripcion, prioridad);
        listaTareas.add(nueva);
        System.out.println("¡Tarea académica registrada con éxito!");
    }

    // 2. Función para buscar una tarea por código
    public void buscarTareaPorCodigo(String codigoBuscar) {
        if (listaTareas.isEmpty()) {
            System.out.println("No hay tareas registradas en el sistema.");
            return;
        }

        boolean encontrado = false;
        for (Tarea t : listaTareas) {
            if (t.getCodigo().equals(codigoBuscar)) {
                System.out.println("¡Tarea Encontrada!");
                System.out.println("Descripción: " + t.getDescripcion() + " | Prioridad: " + 
                        t.getPrioridad() + " | Estado: " + t.getEstado());
                encontrado = true;
                break;
            }
        }

        if (!encontrado) {
            System.out.println("La tarea con código " + codigoBuscar + " no existe.");
        }
    }

    // 3. Función para ordenar las tareas por prioridad
    public void ordenarTareasPorPrioridad() {
        if (listaTareas.size() < 2) {
            System.out.println("No hay suficientes tareas para ordenar.");
            return;
        }

        // Ordena comparando los números de prioridad de menor a mayor
        Collections.sort(listaTareas, (t1, t2) -> Integer.compare(t1.getPrioridad(), t2.getPrioridad()));
        System.out.println("¡Tareas organizadas por nivel de prioridad!");
        
        // Listamos de forma inmediata el resultado para visualizar el orden
        for (Tarea t : listaTareas) {
            System.out.println("- Código: " + t.getCodigo() + " | " + t.getDescripcion() + " [Prioridad: " + 
                    t.getPrioridad() + "] - " + t.getEstado());
        }
    }

    // 4 y 5. Marcar como completada y guardarla en la Pila
    public void completarTarea(String codigoCompletar) {
        if (listaTareas.isEmpty()) {
            System.out.println("La lista de tareas está vacía.");
            return;
        }

        boolean encontrado = false;
        for (Tarea t : listaTareas) {
            if (t.getCodigo().equals(codigoCompletar)) {
                encontrado = true;
                
                if (t.getEstado().equals("Completada")) {
                    System.out.println("Esta tarea ya había sido completada previamente.");
                } else {
                    t.setEstado("Completada");             // 4. Cambiar estado
                    pilaCompletadas.push(t);               // 5. Guardar en la pila (push)
                    System.out.println("¡Felicidades! Completaste la tarea: " + t.getDescripcion());
                }
                break;
            }
        }

        if (!encontrado) {
            System.out.println("No se encontró ninguna tarea con el código proporcionado.");
        }
    }

    // 6. Mostrar la última tarea completada usando peek()
    public void mostrarUltimaCompletada() {
        if (!pilaCompletadas.isEmpty()) {
            Tarea ultima = pilaCompletadas.peek();
            System.out.println("Ultima tarea completada:  ");
            System.out.println("Código: " + ultima.getCodigo() + " | Descripción: " + ultima.getDescripcion());
        } else {
            System.out.println("Aún no has completado ninguna tarea en esta sesión.");
        }
    }
}