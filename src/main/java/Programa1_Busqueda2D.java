/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author macbookair13
 */
public class Programa1_Busqueda2D {

    public static void main(String[] args) {
        // 1. Declaramos una matriz de 3x3 con valores enteros
        int[][] matriz = {
            {10, 20, 30},
            {40, 50, 60},
            {70, 80, 90}
        };

        // 2. Definimos el número que queremos buscar
        int numeroBuscado = 50;

        // 3. Llamamos al método que busca en la matriz
        int[] posicion = buscarEnMatriz(matriz, numeroBuscado);

        // 4. Mostramos el resultado en la consola
        if (posicion[0] == -1) {
            System.out.println("El número " + numeroBuscado + " NO se encontró en la matriz.");
        } else {
            System.out.println("El número " + numeroBuscado + " se encontró en la posición:");
            System.out.println("Fila: " + posicion[0] + " | Columna: " + posicion[1]);
        }
    }

    /**
     * Método que busca un valor en una matriz 2D.
     * Si lo encuentra, devuelve un arreglo con [fila, columna].
     * Si no lo encuentra, devuelve [-1, -1].
     */
    public static int[] buscarEnMatriz(int[][] matriz, int valor) {
        // Recorremos fila por fila
        for (int fila = 0; fila < matriz.length; fila++) {
            // Recorremos cada columna de la fila actual
            for (int col = 0; col < matriz[fila].length; col++) {
                if (matriz[fila][col] == valor) {
                    return new int[]{fila, col}; // Se encontró
                }
            }
        }
        return new int[]{-1, -1}; // No se encontró
    }
}

