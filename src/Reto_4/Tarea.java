package Reto_4;

public class Tarea {
    // Atributos (Características)
    private String codigo;
    private String descripcion;
    private int prioridad; // Ejemplo: 1 (Alta), 2 (Media), 3 (Baja)
    private String estado;

    // Constructor (Tarea inicialmente como Pendiente)
    public Tarea(String codigo, String descripcion, int prioridad) {
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.prioridad = prioridad;
        this.estado = "Pendiente";
    }

    // Métodos Getters para acceder a los datos
    public String getCodigo() {
        return codigo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public int getPrioridad() {
        return prioridad;
    }

    public String getEstado() {
        return estado;
    }

    // Método Setter para modificar el estado cuando se complete
    public void setEstado(String estado) {
        this.estado = estado;
    }
}