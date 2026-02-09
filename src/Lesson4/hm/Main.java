package Lesson4.hm;

import Lesson3.Array;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        System.out.println("1) Создать массив 6 на 6 сразу с числами \n" +
                "2) Перезаписать во все ячейки нули (0)\n" +
                "3) Вывести диагональ снизу вверх слева направо\n" +
                "4) Вывести в шахматном порядке");

        int[][] emptyArray = {
                {1, 2, 3, 4, 5, 6},
                {7, 8, 9, 10, 11, 12},
                {13, 14, 15, 16, 17, 18},
                {19, 20, 21, 22, 23, 24},
                {25, 26, 27, 28, 29, 30},
                {31, 32, 33, 34, 35, 36}
        };

        // замена длинному циклу fori  заполнение нулями
        for (int[] ints : emptyArray) {
            Arrays.fill(ints, 0);
        }

//        for (int i = 0; i < emptyArray.length; i++) {
//            for (int j = 0; j < emptyArray[i].length; j++) {
//                emptyArray[i][j] = 0;
//            }
//        }

        System.out.println("Диагональ снизу вверх слева направо:");
        for (int verticalIndex = 0; verticalIndex < emptyArray.length; verticalIndex++) {
            int[] indexArray = emptyArray[verticalIndex];
            for (int horizontalIndex = 0; horizontalIndex < indexArray.length; horizontalIndex++) {
                if (verticalIndex + horizontalIndex == 5) {
                    System.out.print(indexArray[horizontalIndex] + " ");
                } else {
                    System.out.print(" " + " ");
                }
            }
            System.out.println();
        }
        System.out.println(" ");

        System.out.println("Вывести в шахматном порядке:");
        for (int verticalIndex = 0; verticalIndex < emptyArray.length; verticalIndex++) {
            int[] indexArray = emptyArray[verticalIndex];
            for (int horizontalIndex = 0; horizontalIndex < indexArray.length; horizontalIndex++) {
                if ((verticalIndex + horizontalIndex) % 2 == 0) {
                    System.out.print(indexArray[horizontalIndex] + " ");
                } else {
                    System.out.print(" " + " "); // пустая клетка
                }
            }
            System.out.println();
        }
    }
}
