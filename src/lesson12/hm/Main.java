package lesson12.hm;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        System.out.println("Задание 1: Определение типов данных\n" +
                "Для каждого из приведенных ниже выражений определите, к какому типу данных оно относится (примитивному или ссылочному):\n");
        int x = 10;  // примитивный
        String str = "Hello";  // ссылочный
        boolean isTrue = true;  //примитивный
        double d = 3.14;  //примитивный
        Integer i = new Integer(20);  // ссылочный
        ArrayList<Integer> list = new ArrayList<>(); //ссылочный
        char c = 'a';  // примитивный
        float f = 2.718f;  // примитивный

        System.out.println("Задание 2: Напишите код, который выполняет следующие преобразования:\n" +
                "\n" +
                "Преобразуйте целое число int в строку String.\n" +
                "Преобразуйте строку String, содержащую числовое значение, в целочисленный тип int.\n" +
                "Преобразуйте вещественное число double в целое число int с потерей дробной части.\n");

        // Преобразуйте целое число int в строку String.
        int number = 10;
        String stringNumber = String.valueOf(number);
        System.out.println(stringNumber);

        // Преобразуйте строку String, содержащую числовое значение, в целочисленный тип int.
        String numberStr = "123";
        Integer integerObj = Integer.valueOf(numberStr); // Integer объект
        int intValue = integerObj; // int
        System.out.println(intValue);

        // Преобразуйте вещественное число double в целое число int с потерей дробной части.
        double doubleNumber = 12.9;
        int intFromDouble = (int) doubleNumber;
        System.out.println(intFromDouble);
    }

}
