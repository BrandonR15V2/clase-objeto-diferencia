
class Persona {
    String nombre;
    int edad;
    void saludar() {
        System.out.println("Hola, mi nombre es " + nombre + " y tengo " + edad + " años.");
    }
}
public class Main {
    public static void main(String[] args) {
        Persona p1 = new Persona(); // Objeto 1
        p1.nombre = "Juan";
        p1.edad = 20;
        Persona p2 = new Persona(); // Objeto 2
        p2.nombre = "Ana";
        p2.edad = 25;
        p1.saludar();
        p2.saludar();
    }
}