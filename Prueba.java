package Intercambio;

public class Prueba {
    public static void main(String[] args) {

        // String
        String[] letras = {"A", "B", "C", "D"};
        Intercambio.swap(letras, 1, 3);

        for (String s : letras) {
            System.out.print(s + " ");
        }

        System.out.println();

        // Integer
        Integer[] numeros = {10, 20, 30, 40};
        Intercambio.swap(numeros, 0, 2);

        for (Integer n : numeros) {
            System.out.print(n + " ");
        }
    }
}