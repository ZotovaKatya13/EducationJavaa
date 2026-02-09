package Lesson3;

public class ArryHm2 {
    public static void main(String[] args) {
        // Задача 1. Есть массив чисел от 1 до 30. Выводить в консоль все четные числа, кроме 6, 10, 14. Как только цикл
        // дойдет до 23, остановить вывод и написать в консоль “достигнуто целевое число!”.
        int[] arrayNumbers = new int[30];
        for (int i = 0; i < arrayNumbers.length; i++) { // чтобы создать массив
            arrayNumbers[i] = i + 1;
        }
            for (int index = 0; index < arrayNumbers.length; index++) { // чтобы пройтись по массиву и найти нужное число
                int number = arrayNumbers[index];

                if (number  == 6 || number == 10 || number == 14) {
                    continue;
                }
                if (number  % 2 == 0) {
                    // выводим чётное число
                    System.out.println(number );
                }
                if (number  == 23) {
                    break;
                }
            }



    }
}
