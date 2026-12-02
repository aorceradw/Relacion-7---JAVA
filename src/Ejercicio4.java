public class Ejercicio4 {

    public static void main(String[] args) {
        // arrays del ejemplo del enunciado (pueden ser de tamaños distintos)
        int[] a = {4, 8, 15, 1};
        int[] b = {7, 2, 11, 18,34,33};

        // el array resultado tiene el tamaño del array mas grande
        int tamanio = a.length;
        if (b.length > a.length) {
            tamanio = b.length;
        }
        int[] resultado = new int[tamanio];

        for (int i = 0; i < tamanio; i++) {
            if (i >= a.length) {
                // el primer array ya se ha acabado, cojo el del segundo
                resultado[i] = b[i];
            } else if (i >= b.length) {
                // el segundo array ya se ha acabado, cojo el del primero
                resultado[i] = a[i];
            } else if (a[i] > b[i]) {
                resultado[i] = a[i];
            } else {
                resultado[i] = b[i];
            }
        }

        System.out.print("resultado: ");
        for (int i = 0; i < resultado.length; i++) {
            System.out.print(resultado[i] + " ");
        }
        System.out.println();
    }
}

// hacer con max y min
// luego comparar con un for con minlenght if...else
// rellenar con lo que queda del más largo 