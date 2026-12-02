public class Ejercicio11 {

    public static void main(String[] args) {
        Integer[][] num = {
            {0, 30, 2, 0, 0, 5},
            {75, 0, 0, 0, 0, 0},
            {0, 0, -2, 9, 0, 11}
        };

        // muestro la tabla
        System.out.println("array num   col 0  col 1  col 2  col 3  col 4  col 5");
        for (int i = 0; i < num.length; i++) {
            System.out.print("fila " + i + "       ");
            for (int j = 0; j < num[i].length; j++) {
                System.out.print(num[i][j] + "      ");
            }
            System.out.println();
        }
    }
}