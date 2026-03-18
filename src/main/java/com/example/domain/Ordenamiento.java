/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.domain;

/**
 *
 * @author sebai
 */
public class Ordenamiento {
   public static void countingSort(int[] arr) {
        if (arr == null || arr.length == 0) {
            return;
        }

        // 1. Encontrar el valor máximo en el arreglo para saber el tamaño del conteo
        int max = arr[0];
        for (int num : arr) {
            if (num > max) {
                max = num;
            }
        }

        // 2. Crear el arreglo de conteo (inicializado en 0 por defecto)
        int[] count = new int[max + 1];

        // 3. Contar la frecuencia de cada número
        for (int num : arr) {
            count[num]++;
        }

        // 4. Reconstruir el arreglo original usando los conteos
        int index = 0;
        for (int i = 0; i < count.length; i++) {
            while (count[i] > 0) {
                arr[index] = i; // Asignamos el número 'i'
                index++;
                count[i]--; // Disminuimos el contador de ese número
            }
        }
    }  
}
