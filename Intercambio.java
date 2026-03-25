package Intercambio;

public class Intercambio {

    public static <T> void swap(T[] arreglo, int i, int j) {
        if (i < 0 || j < 0 || i >= arreglo.length || j >= arreglo.length) {
            System.out.println("Índices fuera de rango");
            return;
        }

        T temp = arreglo[i];
        arreglo[i] = arreglo[j];
        arreglo[j] = temp;
    }
}