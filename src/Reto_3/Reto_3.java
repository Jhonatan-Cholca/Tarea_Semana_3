package Reto_3;

import java.util.Scanner;

public class Reto_3 {

    public static void main(String[] args) {
        ServicioTienda servicio = new ServicioTienda();
        Scanner teclado = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n--- SISTEMA DE INVENTARIO DE TIENDA ---");
            System.out.println("1. Agregar producto");
            System.out.println("2. Listar todos los productos");
            System.out.println("3. Buscar producto por código");
            System.out.println("4. Ordenar productos por precio (Menor a Mayor)");
            System.out.println("5. Mostrar productos con stock crítico (< 5 unidades)");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = teclado.nextInt();
            teclado.nextLine(); // Limpiar el buffer del scanner

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese el código del producto: ");
                    String codigo = teclado.nextLine();
                    System.out.print("Ingrese el nombre del producto: ");
                    String nombre = teclado.nextLine();
                    System.out.print("Ingrese el precio: ");
                    double precio = teclado.nextDouble();
                    System.out.print("Ingrese el stock inicial: ");
                    int stock = teclado.nextInt();
                    
                    servicio.agregarProducto(codigo, nombre, precio, stock);
                    break;

                case 2:
                    servicio.listarProductos();
                    break;

                case 3:
                    System.out.print("Ingrese el código a buscar: ");
                    String codigoBuscar = teclado.nextLine();
                    servicio.buscarProductoPorCodigo(codigoBuscar);
                    break;

                case 4:
                    servicio.ordenarProductosPorPrecio();
                    break;

                case 5:
                    servicio.mostrarStockCritico();
                    break;

                case 6:
                    System.out.println("Saliendo del sistema de la tienda...");
                    break;

                default:
                    System.out.println("Opción inválida. Intente de nuevo.");
            }
        } while (opcion != 6);

        teclado.close();
    }
}