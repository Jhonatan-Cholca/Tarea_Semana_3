package Reto_3;

import java.util.ArrayList;
import java.util.Collections;

public class ServicioTienda {
    // Definimos el ArrayList para almacenar los productos de la tienda
    private ArrayList<Producto> listaProductos = new ArrayList<>();

    // 1. Función para agregar un producto
    public void agregarProducto(String codigo, String nombre, double precio, int stock) {
        Producto nuevo = new Producto(codigo, nombre, precio, stock);
        listaProductos.add(nuevo);
        System.out.println("¡Producto agregado con éxito!");
    }

    // 2. Función para listar todos los productos
    public void listarProductos() {
        if (!listaProductos.isEmpty()) {
            System.out.println("--- INVENTARIO DE PRODUCTOS ---");
            for (Producto p : listaProductos) {
                System.out.println("Código: " + p.getCodigo() + " | Nombre: " + p.getNombre() + " | Precio: $" + 
                        p.getPrecio() + " | Stock: " + p.getStock() + " uds.");
            }
        } else {
            System.out.println("El inventario está vacío. No hay productos registrados.");
        }
    }

    // 3. Función para buscar un producto por código (Búsqueda Secuencial)
    public void buscarProductoPorCodigo(String codigoBuscar) {
        if (listaProductos.isEmpty()) {
            System.out.println("El inventario está vacío.");
            return;
        }

        boolean encontrado = false;
        for (Producto p : listaProductos) {
            if (p.getCodigo().equals(codigoBuscar)) {
                System.out.println("¡Producto encontrado!");
                System.out.println("Nombre: " + p.getNombre() + " | Precio: $" + p.getPrecio() + " | Stock: " + 
                        p.getStock() + " uds.");
                encontrado = true;
                break; 
            }
        }

        if (!encontrado) {
            System.out.println("Producto con código " + codigoBuscar + " no encontrado.");
        }
    }

    // 4. Función para ordenar productos por precio de menor a mayor
    public void ordenarProductosPorPrecio() {
        if (listaProductos.size() < 2) {
            System.out.println("No hay suficientes productos para ordenar.");
            return;
        }

        // Collections.sort usa Comparator internamente. 
        // Usamos Double.compare para ordenar los precios decimales de forma ascendente
        Collections.sort(listaProductos, (p1, p2) -> Double.compare(p1.getPrecio(), p2.getPrecio()));

        System.out.println("¡Productos ordenados por precio de menor a mayor con éxito!");
    }

    // 5. Función para mostrar los productos con stock menor a 5 unidades (Filtro)
    public void mostrarStockCritico() {
        if (listaProductos.isEmpty()) {
            System.out.println("El inventario está vacío.");
            return;
        }

        boolean hayCriticos = false;
        System.out.println("--- ALERTAS DE STOCK CRÍTICO (Menos de 5 unidades) ---");
        
        for (Producto p : listaProductos) {
            if (p.getStock() < 5) {
                System.out.println("¡ALERTA! -> Nombre: " + p.getNombre() + " | Código: " + p.getCodigo()
                        + " | Stock Actual: " + p.getStock() + " uds.");
                hayCriticos = true;
            }
        }

        if (!hayCriticos) {
            System.out.println("Todos los productos tienen 5 o más unidades en stock.");
        }
    }
}