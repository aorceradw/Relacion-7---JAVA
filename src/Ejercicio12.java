public class Ejercicio12 {

    public static void main(String[] args) {
        int[][] numeros = new int[4][5];
        int[] sumaFilas = new int[4];
        int[] sumaColumnas = new int[5];
        int total = 0;

        // genero los 20 numeros aleatorios (del 0 al 100) y hago las sumas
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                numeros[i][j] = (int) (Math.random() * 101);
                sumaFilas[i] += numeros[i][j];
                sumaColumnas[j] += numeros[i][j];
                total += numeros[i][j];
            }
        }

        // muestro cada fila con su suma al final
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print(numeros[i][j] + "\t");
            }
            System.out.println("| " + sumaFilas[i]);
        }

        // muestro la linea de las sumas de las columnas y el total
        for (int j = 0; j < 5; j++) {
            System.out.print(sumaColumnas[j] + "\t");
        }
        System.out.println("| " + total);
        
    }
}