import java.util.Scanner;

public class Ejercicio10 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int[] numeros = new int[20];

        // relleno con numeros del 0 al 400
        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = (int) (Math.random() * 401);
        }

        // muestro el array
        for (int i = 0; i < numeros.length; i++) {
            System.out.print(numeros[i] + " ");
        }
        System.out.println();

        System.out.print("que numeros quieres resaltar? (1 - multiplos de 5, 2 - multiplos de 7): ");
        int opcion = teclado.nextInt();

        // muestro otra vez el array, con corchetes en los que toquen
        for (int i = 0; i < numeros.length; i++) {
            if (opcion == 1 && numeros[i] % 5 == 0) {
                System.out.print("[" + numeros[i] + "] ");
            } else if (opcion == 2 && numeros[i] % 7 == 0) {
                System.out.print("[" + numeros[i] + "] ");
            } else {
                System.out.print(numeros[i] + " ");
            }
        }
        System.out.println();

        teclado.close();
    }
}