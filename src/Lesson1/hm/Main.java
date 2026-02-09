package Lesson1.hm;

public class Main {
    public static void main(String[] args) {


        System.out.println("Задача 1: Периметр квадрата со стороной 19");
        int a = 19;

        int perimetrSquare= a*4;
        System.out.println("Периметр квадрата: " + perimetrSquare);


        System.out.println("Задача 2: Периметр прямоугольника с длинной 10 и шириной 5");
        int b = 10;
        int c = 5;

        int perimetrRectangle= 2 * (c + b);
        System.out.println("Периметр прямоугольника: " + perimetrRectangle);


        System.out.println("Задача 3: Периметр трапеции со сторонами 4, 7, 9, 1");
        int d = 4;
        int e = 7;
        int f = 9;
        int j = 1;

        int perimetrTrapezoid = d+e+f+j;
        System.out.println("Периметр трапециии: " + perimetrTrapezoid);
    }

}
