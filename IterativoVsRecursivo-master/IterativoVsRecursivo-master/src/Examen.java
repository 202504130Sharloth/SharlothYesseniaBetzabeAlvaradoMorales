package src;

import java.util.Random;

public class Examen {
    public static void main(String[] args) {
        System.out.println("--- GENERANDO DATOS PARA EL EXCEL ---");
        
        // n para Factorial y Fibonacci
        int[] nsPeque = {5, 10, 15, 20, 25, 30};
        // n para Búsqueda y Burbuja
        int[] nsGrande = {100, 500, 1000, 5000, 10000};

        ejecutarPruebas("FIBONACCI RECURSIVO", nsPeque, 1);
        ejecutarPruebas("BURBUJA ITERATIVO", nsGrande, 2);
    }

    public static void ejecutarPruebas(String nombre, int[] ns, int tipo) {
        System.out.println("\n>>> " + nombre);
        System.out.println("n | Ej 1 | Ej 2 | Ej 3 | Ej 4 | Ej 5");
        for (int n : ns) {
            System.out.print(n + " | ");
            for (int i = 0; i < 5; i++) {
                long inicio = System.nanoTime();
                if (tipo == 1) fibonacciRecursivo(n);
                else burbujaIterativo(generarArreglo(n));
                long fin = System.nanoTime();
                System.out.printf("%.4f | ", (fin - inicio) / 1_000_000.0);
            }
            System.out.println();
        }
    }

    public static long fibonacciRecursivo(int n) {
        if (n <= 1) return n;
        return fibonacciRecursivo(n - 1) + fibonacciRecursivo(n - 2);
    }

    public static void burbujaIterativo(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++)
            for (int j = 0; j < arr.length - i - 1; j++)
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
    }

    public static int[] generarArreglo(int n) {
        int[] arr = new int[n];
        Random r = new Random();
        for (int i = 0; i < n; i++) arr[i] = r.nextInt(10000);
        return arr;
    }
}