package lesson2;

public class Main {
    public static void main(String[] args) {
        System.out.println("Задача 1:Есть ширина и длина стола, есть ширина и длина комнаты. Вывести на консоль, сколько таких" +
                "столов влезет в комнату?");

        double widthOfTable = 154.4;
        double lengthOfTable = 200.86;
        double widthOfRoom = 2000.54;
        double lengthOfRoom = 3154.54;

        double areaOfTable = widthOfTable * lengthOfTable;
        double areaOfRoom = widthOfRoom * lengthOfRoom;

        // если double мы хотим привести к int
        int quantityOfTable = (int) (areaOfRoom/areaOfTable);

        System.out.println("В комнату влезет: " + quantityOfTable + " стола.");

        System.out.println("\n Задача 2: Есть три стороны треугольника, нужно вывести разностороний, равносторонний или" +
                "равнобедренный этот треугольник.");

        int a =11;
        int b = 11;
        int c =11;

        if ( a == b && b == c ) {
            System.out.println("Треугольник: Равносторонний");
        } else if( a == b || b == c || c == a ) {
            System.out.println("Треугольник: Равнобедренный");
        }else {
            System.out.println("Треугольник: Разносторонний");
        }

        System.out.println("\n Задача 3: Необходимо вывести на консоль фразу \"Привет Мир!\" 10 раз");


        for(int i = 0; i<=10; i++) {
            System.out.println("Привет мир");
        }

        System.out.println("\n Задача 4: Напечатать на консоль все четные числа от зо до 50");
        // 1 вариант
        for(int i = 30; i<=50; i=i+2) {
            System.out.println(i);
        }
        // 2 вариант
//        for(int i = 30; i<=50; i=i+1) {
//            if(i % 2 == 0) // проверка числа на четность
//                System.out.println(i);
//        }
        System.out.println("\nЗадача 5: Сколько денег мы вынесем из банка, если у нас уже есть 10 млн и мы будем"+
                "печатать деньги еще 15 дней, таким образом, что сумма будет увеличиваться на 13% ежедневно");

       double cash = 10_000_000;
       int procent = 13;

       for (int day = 1; day <= 15 ; day++) {
           cash = cash + cash * procent / 100;
           System.out.printf("\nПромежуточная сумма: %.2f", cash);
       }
       System.out.printf("\nИтоговая сумма: %.2f", cash);
    }
}
