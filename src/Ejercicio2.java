public class Ejercicio2 {
 
    public static void main(String[] args) {
        // array de ejemplo para probar
        String[] palabras = {"casa", "ordenador", "sol", "programacion", "java"};
 
        // empiezo suponiendo que la primera palabra es la mas larga
        String largo = palabras[0];
 
        // si encuentro una mas larga, me quedo con esa
        for (int i = 1; i < palabras.length; i++) {
            if (palabras[i].length() > largo.length()) {
                largo = palabras[i];
            }
        }
 
        System.out.println("el string mas largo es: " + largo);
    }
}
 