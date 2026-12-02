import java.util.Scanner;

public class Ejercicio6 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("cuantos alumnos hay en la clase? ");
        int numAlumnos = teclado.nextInt();

        // el array se crea con el tamaño que me ha dicho el usuario
        double[] notas = new double[numAlumnos];
        double suma = 0;

        // leo la nota de cada alumno y la voy sumando
        for (int i = 0; i < notas.length; i++) {
            System.out.print("nota del alumno " + (i + 1) + ": ");
            notas[i] = teclado.nextDouble();
            suma += notas[i];
        }

        double media = suma / numAlumnos;
        System.out.println("la nota media del grupo es: " + media);

        // recorro otra vez el array para ver quien esta por encima de la media
        System.out.println("alumnos con nota superior a la media:");
        for (int i = 0; i < notas.length; i++) {
            if (notas[i] > media) {
                System.out.println("alumno " + (i + 1) + " con un " + notas[i]);
            }
        }

        teclado.close();
    }
}