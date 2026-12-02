import java.util.Scanner;

public class Ejercicio5 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int[] numeros = new int[10];

        // leo los 10 numeros y los guardo en el array
        for (int i = 0; i < numeros.length; i++) {
            System.out.print("introduce el numero " + (i + 1) + ": ");
            numeros[i] = teclado.nextInt();
        }

        int sumaPositivos = 0;
        int cantidadPositivos = 0;
        int sumaNegativos = 0;
        int cantidadNegativos = 0;

        // separo los positivos de los negativos (el 0 no cuenta en ninguno)
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] > 0) {
                sumaPositivos += numeros[i];
                cantidadPositivos++;
            } else if (numeros[i] < 0) {
                sumaNegativos += numeros[i];
                cantidadNegativos++;
            }
        }

        // compruebo que haya numeros para no dividir entre cero
        if (cantidadPositivos > 0) {
            double mediaPositivos = (double) sumaPositivos / cantidadPositivos;
            System.out.println("media de los positivos: " + mediaPositivos);
        } else {
            System.out.println("no has introducido numeros positivos");
        }

        if (cantidadNegativos > 0) {
            double mediaNegativos = (double) sumaNegativos / cantidadNegativos;
            System.out.println("media de los negativos: " + mediaNegativos);
        } else {
            System.out.println("no has introducido numeros negativos");
        }

        teclado.close();
    }
}