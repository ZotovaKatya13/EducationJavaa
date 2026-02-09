package Lesson4;

import java.net.SocketOption;

public class twoArray {
    public static void main(String[] args) {
        // Создать двумерный массив с числами и вывести на консоль
        int[][] numbers = {
                {1, 2, 3},
                {4, 3, 6},
                {3, 8, 9},
                {0, 5, 7}
        };
        // чтобы достать цифру 3
        System.out.println(numbers[0][2]);

        // Создание пустого двумерного массива
        int[][] emptyArray = new int[10][10];
        System.out.println("\n Вывод всех элементов в консоль");
        // цикл по массиву emptyArray по вертикали (сверху вниз) или по строкам
        for (int verticalIndex = 0; verticalIndex < emptyArray.length; verticalIndex++) {
            // Достаем строку
            int[] nestedArray = emptyArray[verticalIndex];
            // Цикл по строке слева на право по горизонтали
            for (int horizontalIndex = 0; horizontalIndex < nestedArray.length; horizontalIndex++) {
                // печать в консоль содержимого ячейки строки без переноса на новую строку
                System.out.print(nestedArray[horizontalIndex] + " ");
            }
            // перенос на новую строку
            System.out.println();
        }

        System.out.println("Вывод всех ячеек по диагонали");
        // Создание пустого двумерного массива
        int[][] emptyArray2 = new int[10][10];
        System.out.println("\n Вывод всех элементов в консоль");

        for (int verticalIndex = 0; verticalIndex < emptyArray2.length; verticalIndex++) {
            int[] nestedArray = emptyArray2[verticalIndex];
            for (int horizontalIndex = 0; horizontalIndex < nestedArray.length; horizontalIndex++) {
                if (verticalIndex == horizontalIndex) {
                    System.out.print(nestedArray[horizontalIndex] + " ");
                } else {
                    System.out.print(" " + " ");
                }
            }
            System.out.println();
        }
//        for (int verticalIndex = 0; verticalIndex < emptyArray2.length; verticalIndex++) {
//            int[] nestedArray = emptyArray2[verticalIndex];
//            for (int horizontalIndex = 0; horizontalIndex < nestedArray.length; horizontalIndex++){
//                if(verticalIndex+horizontalIndex %2 == 0){
//                    System.out.print(nestedArray[horizontalIndex] + " ");
//                } else {
//                    System.out.print("  "); // пустая клетка
//                }
//            }
//        }
    }
}
