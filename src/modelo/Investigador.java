package modelo;

public class Investigador {
    private String nombre;
    private int edad;

    public Investigador(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    public String getNombre() { return nombre; }
    public int getEdad() { return edad; }
}
