package Test;

public class Array {
    public static void main(String[] args) {
        System.out.println("Массив с числами");
        int [] arrayNumbers = {11, 24, 33, 41, 50};
        arrayNumbers[4] = 100; // можно поменять/присвоить на  другое значение
        for (int i = 0; i < arrayNumbers.length; i++) {
            System.out.println(arrayNumbers.length); // 50 получить последнее число
            // выведет значение массива указанное в скобках
            System.out.println(arrayNumbers[4]); // считаем с 0
            System.out.println(arrayNumbers[i]); // выведет все числа из массива
        }
        System.out.println("\nПустой массив");
        int [] arrayNumbers2 = new int[20];
        arrayNumbers2[0] = 0;
        arrayNumbers2[1] = 1;
        arrayNumbers2[2] = 2;
        arrayNumbers2[19] = 111;

        String[] lineArray = new String [3];
        lineArray[1] = "Hello!";
        System.out.println(lineArray[1]);
    }
}
