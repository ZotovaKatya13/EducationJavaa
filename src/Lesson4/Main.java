package Lesson4;

public class Main {
    public static void main(String[] args) {
        System.out.println("Создать пустой массив на 10 ячеек для целых чисел и прочитать его значения");
        int[] emptyArryay = new int[10];
        // int index;
        for (int index = 0; index < emptyArryay.length; index++) {
            emptyArryay[index] = index + 1;
            System.out.println(emptyArryay[index]);
        }
        //2) Есть массив цифр {3, 5, 8, 33, 55, 4, 1, 65, 36, 98}
        // а) Вывести его на консоль с обратной стороны
       // б) только те числа, которые содержат цифру 5
        int[] ListArryay = {3, 5, 8, 33, 55, 4, 1, 65, 36, 98};
        for (int index = ListArryay.length - 1; index >= 0; index--) {
            // System.out.println(ListArryay[index]);
            int number = ListArryay[index];
            String stringNumber = String. valueOf(number);// статический метод, который превращает любое значение (число, булево, объект) в строку.
            if (stringNumber.contains ("5")) { // проверяет, содержится ли символ "5" внутри строки
                System.out.println(stringNumber);
            }

        }


    }
}
