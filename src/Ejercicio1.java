import java.util.Scanner;

public class Ejercicio1 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        // array de ejemplo para probar
        int[] numeros = {3, 7, 2, 7, 9, 7, 1, 3};

        System.out.print("introduce el valor que quieres buscar: ");
        int valor = teclado.nextInt();

        // recorro el array y cuento cada vez que aparece el valor
        int contador = 0;
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] == valor) {
                contador++;
            }
        }

        System.out.println("el " + valor + " aparece " + contador + " veces en el array");

        teclado.close();
    }
}