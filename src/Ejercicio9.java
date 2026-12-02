public class Ejercicio9 {

    public static void main(String[] args) {
        int[] numeros = new int[20];
        int[] resultado = new int[20];

        // relleno el array con numeros del 0 al 100
        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = (int) (Math.random() * 101);
        }

        System.out.print("array original: ");
        for (int i = 0; i < numeros.length; i++) {
            System.out.print(numeros[i] + " ");
        }
        System.out.println();

        // posicion donde voy guardando en el array nuevo
        int posicion = 0;

        // primero guardo los pares
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] % 2 == 0) {
                resultado[posicion] = numeros[i];
                posicion++;
            }
        }

        // despues guardo los impares
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] % 2 != 0) {
                resultado[posicion] = numeros[i];
                posicion++;
            }
        }

        System.out.print("pares primero: ");
        for (int i = 0; i < resultado.length; i++) {
            System.out.print(resultado[i] + " ");
        }
        System.out.println();
    }
}