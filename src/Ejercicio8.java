import java.util.Scanner;

public class Ejercicio8 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int[] numeros = new int[100];

        // relleno el array con numeros aleatorios del 0 al 20
        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = (int) (Math.random() * 21);
        }

        // muestro los numeros separados por espacios
        for (int i = 0; i < numeros.length; i++) {
            System.out.print(numeros[i] + " ");
        }
        System.out.println();

        // pido los dos valores
        System.out.print("valor que quieres cambiar: ");
        int viejo = teclado.nextInt();
        System.out.print("valor nuevo: ");
        int nuevo = teclado.nextInt();

        // cambio todos los viejos por el nuevo
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] == viejo) {
                numeros[i] = nuevo;
            }
        }

        // muestro el array otra vez
        for (int i = 0; i < numeros.length; i++) {
            System.out.print(numeros[i] + " ");
        }
        System.out.println();

        teclado.close();
    }
}