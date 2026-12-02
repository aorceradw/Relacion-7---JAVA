import java.util.Scanner;

public class Ejercicio3 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        // array de ejemplo para probar
        String[] palabras = {"manzana", "pera", "melon", "naranja", "mandarina", "platano"};

        System.out.print("introduce una letra: ");
        char letra = teclado.next().charAt(0);

        System.out.println("strings que empiezan por " + letra + ":");

        boolean encontrado = false;
        for (int i = 0; i < palabras.length; i++) {
            // miro la primera letra de cada palabra y la comparo con la letra
            if (palabras[i].charAt(0) == letra) {
                System.out.println(palabras[i]);
                encontrado = true;
            }
        }

        if (!encontrado) {
            System.out.println("no hay ningun string que empiece por " + letra);
        }

    }
}