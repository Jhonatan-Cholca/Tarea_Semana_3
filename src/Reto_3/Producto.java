package Reto_3;

public class Producto {
    // Atributos (Características)
    private String codigo;
    private String nombre;
    private double precio;
    private int stock;

    // Constructor (Crea el objeto con sus datos)
    public Producto(String codigo, String nombre, double precio, int stock) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    // Métodos Getters para acceder a los datos de forma segura
    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public int getStock() {
        return stock;
    }
}