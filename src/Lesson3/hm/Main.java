package Lesson3.hm;

public class Main {
    public static void main(String[] args) {
        // Задача 1. Есть массив чисел от 1 до 30. Выводить в консоль все четные числа, кроме 6, 10, 14. Как только цикл
        // дойдет до 23, остановить вывод и написать в консоль “достигнуто целевое число!”.
        int[] numbers = new int[30];

        // заполняем массив числами 1..30
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = i + 1;
        }

        // перебираем массив
        for (int index = 0; index < numbers.length; index++) { // можно использовать название переменной i

            // если дошли до 23 — прерываем цикл
            if (numbers[index] == 23) {
                System.out.println("достигнуто целевое число!");
                break;
            }
            // исключаем 6, 10, 14
            if (numbers[index] == 6 || numbers[index]  == 10 || numbers[index]  == 14) {
                continue;
            }
            // проверяем чётность
            if (numbers[index] % 2 == 0) {
                continue;
                // выводим чётное число
                //System.out.println(numbers[index]);
            }
        }

        String text = "Я Java разработчик";
        String result = "";

        for (int i = text.length() - 1; i >= 0; i--) {
            result = result + text.charAt(i); // разделяет слово на отдельные буквы?
        }

        System.out.println(result);
    }
    }
