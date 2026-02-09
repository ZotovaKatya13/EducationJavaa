package Lesson3;

public class Main {
    public static void main(String[] args) {
//        for (int number = 0; number < 10; number++) {
//            // if(number !=2 && number !=5)
//            if (number == 2 || number == 5) {
//                continue;
//            }
//            System.out.println(number);
//        }
//
//        System.out.println("Задача 2: Выводить все дни с начала года до 15 дня в месяце, прекратить на 5 дне 6 месяца");
//        for (int month = 1; month < 13; month++) {
//
//            for (int day = 1; day < 32; day++) {
//                if (day > 15) {
//                    break;
//                }
//                if (month == 6 && day == 5) {
//                    return;
//                }
//                System.out.println("Месяц: " + month + " День: " + day);
//            }
//        }
//
//        System.out.println("Пример работы с массивами");
//        // массив с числами
//        long[] arrayForLongNumbers = {1,6,4,87,53,3,667};
//        for (int index = 0; index < arrayForLongNumbers.length; index++) {
//            System.out.println(arrayForLongNumbers[index]);
//        }
        // массив пустой
        double[] arrayForDoubleNumbers = new double[8];

        System.out.println("=======");
       //  запишем в пустой массив 3 числа 1.57, 2.76, 89.99
        arrayForDoubleNumbers[2] = 1.57;
        arrayForDoubleNumbers[0] = 2.76;
        arrayForDoubleNumbers[3] = 89.99;
        // считаем значения из каждой ячейки
        System.out.println("Вывод в консоль частичного пустого массива");
        for (int index = 0; index < arrayForDoubleNumbers.length; index++) {
           // arrayForDoubleNumbers[index] = index+1;
            System.out.println(arrayForDoubleNumbers[index]);
        }

        System.out.println("Задача 3: Есть массив чисел, нужно вывести на консоль только четные числа," +
                "в обратном порядке, все в одну строку, разделенные пробелом. Числа для массива {1,4,2,5,78,8,4,1,5,6,98}");
        int[] intNumber = {1, 4, 2, 5, 78, 8, 4, 1, 5, 6, 98};
        for (int index = intNumber.length - 1; index >= 0; index--) {
            int number = intNumber[index];
            if (number % 2 == 0) {
                System.out.println(number + " ");
            }
        }

        int a = 6;
        String[] linesArray = new String[a];
        linesArray[0] = "Привет!";

        long[] logArray = new long[a];
        int[] array = new int[5];
        array[0] = 10;
        array[1] = 20;
        array[2] = 30;
        array[3] = 40;
        for (int index = array.length - 1; index >= 0; index--) {
            System.out.println(array[index]);
        }

// пример с каталогом
System.out.println("===");
        // заводим пустой массив
        int[] intArray = new int[20];
        intArray[0] = 1;
        // задаем значения массиву
        for (int index = 0; index < intArray.length; index++) {
            intArray[index] = index + 10;
            // считаем значения из каждой ячейки
            System.out.println(intArray[index]);
        }

        int[] intArray2 = new int[40];
        for (int index = 0; index < intArray.length; index++) {
            intArray2[index] = intArray[index];
        }
        for (int index = intArray.length; index < intArray2.length; index++) {
            intArray2[index] = index;
        }

        for (int index = 0; index < intArray2.length; index++) {
            System.out.println(intArray2[index]);
        }
    }

}
