package Reto_2;

import java.util.Stack;
import java.util.ArrayList;
import java.util.Collections;

public class ServicioHistorial {
    private Stack<PaginaWeb> pilaHistorial = new Stack<>();

    // 1. Función para visitar una nueva página
    public void visitarPagina(String url) {
        PaginaWeb nuevaPagina = new PaginaWeb(url);
        pilaHistorial.push(nuevaPagina); 
        System.out.println("¡Visitando: " + url + "!");
    }

    // 2. Función para volver a la página anterior
    public void volverPaginaAnterior() {
        if (!pilaHistorial.isEmpty()) {
            PaginaWeb eliminada = pilaHistorial.pop();
            System.out.println("Saliendo de: " + eliminada.getUrl());

            if (!pilaHistorial.isEmpty()) {
                System.out.println("Ahora te encuentras en: " + pilaHistorial.peek().getUrl());
            } else {
                System.out.println("No hay más páginas en el historial.");
            }
        } else {
            System.out.println("El historial está vacío. No puedes retroceder.");
        }
    }

    // 3. Función para mostrar el historial actual (Más reciente primero)
    public void mostrarHistorial() {
        if (!pilaHistorial.isEmpty()) {
            System.out.println("--- HISTORIAL DE NAVEGACIÓN ---");
            for (int i = pilaHistorial.size() - 1; i >= 0; i--) {
                PaginaWeb p = pilaHistorial.get(i);
                System.out.println("-> " + p.getUrl());
            }
        } else {
            System.out.println("El historial está vacío.");
        }
    }

    // 4. Función para buscar si una página fue visitada
    public void buscarPagina(String urlBuscar) {
        if (pilaHistorial.isEmpty()) {
            System.out.println("El historial está vacío.");
            return;
        }

        boolean encontrado = false;
        for (PaginaWeb p : pilaHistorial) {
            if (p.getUrl().equalsIgnoreCase(urlBuscar)) {
                System.out.println("¡Página encontrada en el historial! -> " + p.getUrl());
                encontrado = true;
                break;
            }
        }

        if (!encontrado) {
            System.out.println("La página '" + urlBuscar + "' no se encuentra en el historial.");
        }
    }

    // 5. Función para mostrar el reporte ordenado alfabéticamente
    public void mostrarReporteOrdenado() {
        if (pilaHistorial.isEmpty()) {
            System.out.println("No hay páginas para generar un reporte.");
            return;
        }

        ArrayList<PaginaWeb> listaAuxiliar = new ArrayList<>(pilaHistorial);

        // Ordenamiento directo por URL
        Collections.sort(listaAuxiliar, (p1, p2) -> p1.getUrl().compareToIgnoreCase(p2.getUrl()));

        System.out.println("--- REPORTE DE PÁGINAS VISITADAS (Orden Alfabético) ---");
        for (PaginaWeb p : listaAuxiliar) {
            System.out.println("- " + p.getUrl());
        }
    }
}