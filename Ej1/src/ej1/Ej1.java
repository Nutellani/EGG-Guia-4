/*n
1. Realizar un programa para que una Persona pueda adoptar un Perro. Vamos a
contar de dos clases. Perro, que tendrá como atributos: nombre, raza, edad y
tamaño; y la clase Persona con atributos: nombre, apellido, edad, documento y
Perro. Ahora deberemos en el main crear dos Personas y dos Perros. Después,
vamos a tener que pensar la lógica necesaria para asignarle a cada Persona un
Perro y por ultimo, mostrar desde la clase Persona, la información del Perro y
de la Persona.
 */
package ej1;

import java.util.Scanner;

public class Ej1 {

    static Scanner sc = new Scanner(System.in).useDelimiter("\n");

    public static void main(String[] args) {

        Persona pe1 = crearPersona(1);
        Persona pe2 = crearPersona(2);

        addPerro(pe1, 1);
        addPerro(pe2, 2);
        
        System.out.println(pe1);
        System.out.println(pe2);

    }

    private static Persona crearPersona(int n) {

        System.out.println("Ingrese los datos del pe " + n + " :)");

        System.out.print("Ingrese el Nombre del pe: ");
        String nombre = sc.next();
        System.out.print("Ingrese el Apellido del pe: ");
        String apellido = sc.next();
        System.out.print("Ingrese la Edad del pe: ");
        Integer edad = sc.nextInt();
        System.out.print("Ingrese el DNI del pe: ");
        Integer dni = sc.nextInt();
        System.out.println("");
        return new Persona(nombre, apellido, edad, dni);
    }

    private static void addPerro(Persona persona, int n) {

        System.out.println("Ingrese los datos del chikitin :) del pe " + n);
        
        System.out.print("Primero el nombre del chikitin :D ");
        String nombre = sc.next();
        System.out.print("La raza: ");
        String raza = sc.next();
        System.out.print("La edad del chamaco: ");
        Integer edad = sc.nextInt();
        System.out.print("Y el tamaño en cm: ");
        Double tamanio = sc.nextDouble();
        System.out.println("");
        
        Perro perro = new Perro(nombre, raza, edad, tamanio);

        persona.setPerro(perro);

    }
}
