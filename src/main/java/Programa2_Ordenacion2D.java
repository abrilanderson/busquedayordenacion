/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author macbookair13
 */
public class Programa2_Ordenacion2D {

    public static void main(String[] args) {
        // 1) Declaramos una matriz 3x3 con valores enteros
        int[][] matriz = {
            {9, 3, 7},
            {2, 8, 5},
            {6, 1, 4}
        };

        // 2) Elegimos la fila a ordenar (recuerda: las filas empiezan en 0)
        int filaObjetivo = 1; // 0 = primera fila, 1 = segunda, 2 = tercera

        // 3) Mostramos la matriz original
        System.out.println("Matriz original:");
        imprimirMatriz(matriz);

        // 4) Ordenamos SOLO la fila indicada con Bubble Sort (ascendente)
        bubbleSortFila(matriz, filaObjetivo);

        // 5) Mostramos la matriz después de ordenar la fila elegida
        System.out.println("\nMatriz con la fila " + filaObjetivo + " (0-index) ordenada ascendentemente:");
        imprimirMatriz(matriz);
    }

    /**
     * Ordena en orden ASC la fila 'fila' de la matriz usando Bubble Sort.
     * Si la fila no existe, muestra un mensaje y no hace nada.
     */
    public static void bubbleSortFila(int[][] matriz, int fila) {
        // Validamos que la fila exista
        if (fila < 0 || fila >= matriz.length) {
            System.out.println("Error: la fila " + fila + " está fuera de rango.");
            return;
        }

        int n = matriz[fila].length;

        // Algoritmo Bubble Sort clásico sobre la FILA indicada
        // Recorremos varias "pasadas"
        for (int i = 0; i < n - 1; i++) {
            boolean huboIntercambio = false;

            // En cada pasada, comparamos parejas y "burbujeamos" el mayor hacia la derecha
            for (int j = 0; j < n - 1; j++) {
                if (matriz[fila][j] > matriz[fila][j + 1]) {
                    // Intercambio
                    int temp = matriz[fila][j];
                    matriz[fila][j] = matriz[fila][j + 1];
                    matriz[fila][j + 1] = temp;
                    huboIntercambio = true;
                }
            }

            // Optimización: si en una pasada no hubo intercambios, ya está ordenado
            if (!huboIntercambio) {
                break;
            }
        }
    }

    /**
     * Imprime la matriz en formato de filas y columnas.
     */
    public static void imprimirMatriz(int[][] m) {
        for (int fila = 0; fila < m.length; fila++) {
            for (int col = 0; col < m[fila].length; col++) {
                System.out.print(m[fila][col] + "\t");
            }
            System.out.println();
        }
    }
}

