package lesson5;

import java.util.Scanner;

public class FigurePerimeterCalculator {
    public static void main(String[] args) {
        System.out.println("Добрый день! Я калькулятор периметров.");
        System.out.println("Выберите фигуру по которой вы хотите посчитать периметр: ");
        System.out.println("1 - треугольник");
        System.out.println("2 - квадрат");
        System.out.println("3 - круг");
        System.out.println("4 - трапеция");
        System.out.println("5 - овал");

        Scanner scanner = new Scanner(System.in);
        int userChoice = scanner.nextInt();

        while (userChoice != 0) {
            if (userChoice == 1) {
                //todo реализовать подсчет периметра треугольника
                System.out.println("Введите сторону а");
                int a = scanner.nextInt();
                System.out.println("Введите сторону b");
                int b = scanner.nextInt();
                System.out.println("Введите сторону c");
                int c = scanner.nextInt();
                int perimeter = MathUtils.calculateTrianglePerimeter(a, b, c);
                System.out.println("Периметр треугольника: " + perimeter);


            } else if (userChoice == 2) {
                //todo реализовать подсчет периметра треугольника и остальных фигур
            } else {
                System.out.println("Такого пункта в меню пока нет");
            }
        }
        System.out.println("Спасибо, что воспользовались программой!");
    }
}
