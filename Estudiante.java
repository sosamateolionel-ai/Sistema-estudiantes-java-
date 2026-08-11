public class Estudiante {

    String nombre;
    int legajo;
    double nota1;
    double nota2;

    double promedio() {
        double promedio = (nota1 + nota2) / 2;
        return promedio;
    }

    void aprobar() {

        double prom = promedio();

        if (prom >= 6)
            System.out.println(nombre + " ha aprobado con un promedio de " + prom);
        else
            System.out.println(nombre + " ha desaprobado con un promedio de " + prom);
    }

    void mostrarDatos() {

        System.out.println("");
        System.out.println("Nombre: " + nombre);
        System.out.println("Legajo: " + legajo);
        System.out.println("Nota 1: " + nota1);
        System.out.println("Nota 2: " + nota2);
        System.out.println("Promedio: " + promedio());

        aprobar();

        System.out.println("");
    }

    public static void main(String[] args) {

        Estudiante estudiante1 = new Estudiante();
        estudiante1.nombre = "Juan";
        estudiante1.legajo = 12345;
        estudiante1.nota1 = 7.5;
        estudiante1.nota2 = 8.0;

        estudiante1.mostrarDatos();

        Estudiante estudiante2 = new Estudiante();
        estudiante2.nombre = "Pepe";
        estudiante2.legajo = 54321;
        estudiante2.nota1 = 6.0;
        estudiante2.nota2 = 5.5;

        estudiante2.mostrarDatos();

        Estudiante estudiante3 = new Estudiante();
        estudiante3.nombre = "Manolo";
        estudiante3.legajo = 643725;
        estudiante3.nota1 = 4.0;
        estudiante3.nota2 = 5.0;

        estudiante3.mostrarDatos();
    }
}