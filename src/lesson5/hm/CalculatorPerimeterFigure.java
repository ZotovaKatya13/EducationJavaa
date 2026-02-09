package lesson5.hm;

import lesson5.MathUtils;

import java.util.Scanner;

public class CalculatorPerimeterFigure {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("Добрый день! Я калькулятор периметров.");

            System.out.println("Выберите фигуру по которой вы хотите посчитать периметр: ");
            System.out.println("1 - треугольник");
            System.out.println("2 - квадрат");
            System.out.println("3 - круг");
            System.out.println("4 - трапеция");
            System.out.println("5 - овал");

            System.out.print("Введите номер: ");
            int userChoice = scanner.nextInt();

            while (userChoice != 0) {
                if (userChoice == 1) {
                    System.out.println("Введите сторону а");
                    int a = scanner.nextInt();
                    System.out.println("Введите сторону b");
                    int b = scanner.nextInt();
                    System.out.println("Введите сторону c");
                    int c = scanner.nextInt();
                    int perimeter = CalculationMethods.calculateTrianglePerimeter(a, b, c);
                    System.out.println("Периметр треугольника: " + perimeter);

                } else if (userChoice == 2) {
                    System.out.println("Введите сторону а");
                    int a = scanner.nextInt();
                    System.out.println("Введите сторону b");
                    int b = scanner.nextInt();
                    System.out.println("Введите сторону c");
                    int c = scanner.nextInt();
                    System.out.println("Введите сторону d");
                    int d = scanner.nextInt();
                    int perimeterSquare = CalculationMethods.calculatePerimeterSquare(a, b, c, d);
                    System.out.println("Периметр квадрата: " + perimeterSquare);

                } else if (userChoice == 3) {
                    System.out.println("Введите радиус окружности ");
                    double radius = scanner.nextInt();
                    double perimeterCircle = CalculationMethods.calculatePerimeterCircle(radius);
                    System.out.printf("Периметр круга: %.2f\n", perimeterCircle);

                    // короткая запись, когда мы все расчеты переносим в метод
                } else if (userChoice == 4) {
                    int perimeter = CalculationMethods.calculateAndPrintTrapezoidPerimeter();
                    System.out.println("Периметер трапеции: " + perimeter);
                }
                // вынести этот else if отдельно в класс и создать ему отдельный метод calculatePerimeterTrapezoid
                // который будет просить сразу и ввод чисел и будет выводить результат

                else if (userChoice == 5) {
                    System.out.println("Введите большую полуось (a): ");
                    double a = scanner.nextDouble();
                    System.out.println("Введите малую полуось (b): ");
                    double b = scanner.nextDouble();
                    double perimeter = CalculationMethods.calculatePerimeterOval(a, b);
                    System.out.println("Периметр овала: " + String.format("%.2f", perimeter));

                } else {
                    System.out.println("Такого пункта в меню пока нет");
                }
                break;
            }
            System.out.println("Спасибо, что воспользовались программой!");
           // break;

        }
//        scanner.close();
    }
}


