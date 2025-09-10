import java.util.Arrays;
import java.util.Random;

public class Main {

    // ----------- Búsqueda Lineal -----------
    public static int busquedaLineal(int[] arr, int valor) {
        int comparaciones = 0;
        for (int i = 0; i < arr.length; i++) {
            comparaciones++;
            if (arr[i] == valor) {
                System.out.println("Búsqueda Lineal: Encontrado en índice " + i);
                System.out.println("Comparaciones realizadas: " + comparaciones);
                return i;
            }
        }
        System.out.println("Búsqueda Lineal: No encontrado");
        System.out.println("Comparaciones realizadas: " + comparaciones);
        return -1;
    }

    // ----------- Búsqueda Binaria -----------
    public static int busquedaBinaria(int[] arr, int valor) {
        int comparaciones = 0;
        int inicio = 0;
        int fin = arr.length - 1;

        while (inicio <= fin) {
            comparaciones++;
            int medio = (inicio + fin) / 2;

            if (arr[medio] == valor) {
                System.out.println("Búsqueda Binaria: Encontrado en índice " + medio);
                System.out.println("Comparaciones realizadas: " + comparaciones);
                return medio;
            } else if (arr[medio] < valor) {
                inicio = medio + 1;
            } else {
                fin = medio - 1;
            }
        }

        System.out.println("Búsqueda Binaria: No encontrado");
        System.out.println("Comparaciones realizadas: " + comparaciones);
        return -1;
    }

    // ----------- Main -----------
    public static void main(String[] args) {
        // Generar un arreglo de 20 números aleatorios
        int[] arr = new int[20];
        Random rand = new Random();
        for (int i = 0; i < arr.length; i++) {
            arr[i] = rand.nextInt(100) + 1; // números entre 1 y 100
        }

        // Mostrar arreglo original
        System.out.println("Arreglo generado:");
        System.out.println(Arrays.toString(arr));

        // Ordenar el arreglo para la búsqueda binaria
        Arrays.sort(arr);
        System.out.println("\nArreglo ordenado (para búsqueda binaria):");
        System.out.println(Arrays.toString(arr));

        // Probar búsquedas con un número que sí esté y uno que no
        int valorSi = arr[5]; // un valor que sí está
        int valorNo = 200;    // un valor que no está en el rango

        System.out.println("\nProbando con valor que SÍ está: " + valorSi);
        busquedaLineal(arr, valorSi);
        busquedaBinaria(arr, valorSi);

        System.out.println("\nProbando con valor que NO está: " + valorNo);
        busquedaLineal(arr, valorNo);
        busquedaBinaria(arr, valorNo);
    }
}
