package Test;

public class emptyArrat {
    public static void main(String[] args) {
        System.out.println("Создай пустой массив и добавь в него 3 элемента по одному. Затем выведи получившийся массив на экран.");
        int[] emptyArray = new int[3];
        emptyArray[0] = 1;
        emptyArray[1] = 2;
        emptyArray[2] = 3;
        for (int index = 0; index < emptyArray.length; index++) {
            System.out.println(emptyArray[index]);
        }
        System.out.println("Дан массив чисел: [3, 7, 2, 9, 4]. Найди и выведи: 1)Самое большое число 2)Самое маленькое число");
        int[] emptyArray1 = {3, 7, 2, 9, 4};
        int max = emptyArray1[0]; // создали переменную макс в которой будет храниться макс число, изначально = 0
        int min = emptyArray1[0];
        for (int index = 0; index < emptyArray1.length; index++) {
            int num = emptyArray1[index];
            if (num > max) { // мы сравниваем число из цикла с макс значением, если число больше, присваеваем это число переменной max и в следующей итерации будет сравниваться уже другое число
                max = num;
            }
            if (num < min) {
                min = num;
            }
        }
        System.out.println("Максимум: " + max);
        System.out.println("Минимальное: " + min);

        System.out.println("Посчитать сумму всех чисел из массива");
        int[] emptyArray2 = {5, 2, 8, 1, 4};
        int sum = 0;
        for (int index = 0; index < emptyArray2.length; index++) {
            int num = emptyArray2[index];
            sum = sum + num;
        }
        System.out.println(sum);

        System.out.println("Посчитать количество всех элементов двумерного массива");
        int[][] matrix = {
                {0, 0, 0},
                {4, 5, 6}
        };
        int count = 0;
        for (int verticalindex = 0; verticalindex < matrix.length; verticalindex++) {
            int[] verticalArray = matrix[verticalindex];
            for (int horizontalindex = 0; horizontalindex < verticalArray.length; horizontalindex++) {
                System.out.println(verticalArray[horizontalindex]);
                count++; // увеличиваем счётчик на 1
            }
        }
        System.out.println("Количество элементов: " + count);
    }

}
