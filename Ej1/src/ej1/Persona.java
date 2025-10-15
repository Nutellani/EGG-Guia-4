package ej1;

public class Persona {

    private String nombre;
    private String apellido;
    private Integer edad;
    private final int DNI;
    private Perro perro;
    
    public Persona(String nombre, String apellido, Integer edad, int DNI) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.DNI = DNI;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public Integer getEdad() {
        return edad;
    }

    public void setEdad(Integer edad) {
        this.edad = edad;
    }

    public int getDNI() {
        return DNI;
    }

    public Perro getPerro() {
        return perro;
    }

    public void setPerro(Perro perro) {
        this.perro = perro;
    }

    @Override
    public String toString() {
        return "Persona " + nombre + " de apellido " + apellido + ", edad " + edad + ", DNI " + DNI + "\nTiene el cachorrín :) " + perro;
    }
    
}
