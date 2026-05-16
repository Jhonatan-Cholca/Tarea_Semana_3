package Reto_1;

public class Paciente {
    // Atributos (Características)
    private String nombre;
    private String cedula;
    private String tipoConsulta;

    // Constructor (Sirve para crear el objeto con sus datos)
    public Paciente(String nombre, String cedula, String tipoConsulta) {
        this.nombre = nombre;
        this.cedula = cedula;
        this.tipoConsulta = tipoConsulta;
    }

    // Métodos Getters para acceder a los datos
    public String getNombre() {
        return nombre;
    }

    public String getCedula() {
        return cedula;
    }

    public String getTipoConsulta() {
        return tipoConsulta;
    }
}