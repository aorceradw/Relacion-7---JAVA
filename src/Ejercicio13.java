public class Ejercicio13 {

    public static void main(String[] args) {
        String[] pais = {"España", "Rusia", "Japón", "Australia"};
        int[][] estaturas = new int[4][10];

        // genero las estaturas entre 140 y 210
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 10; j++) {
                estaturas[i][j] = (int) (Math.random() * 71) + 140;
            }
        }

        System.out.println("\t\t\t\t\t\t\t MED MIN MAX");

        for (int i = 0; i < 4; i++) {
            int suma = 0;
            int min = estaturas[i][0];
            int max = estaturas[i][0];

            // nombre del pais sacado del array
            System.out.printf("%10s: ", pais[i]);

            for (int j = 0; j < 10; j++) {
                System.out.print(estaturas[i][j] + " ");
                suma += estaturas[i][j];

                // miro si es el minimo o el maximo
                if (estaturas[i][j] < min) {
                    min = estaturas[i][j];
                }
                if (estaturas[i][j] > max) {
                    max = estaturas[i][j];
                }
            }

            // la media sin decimales
            int media = suma / 10;

            System.out.println("| " + media + " " + min + " " + max);
        }
    }
}