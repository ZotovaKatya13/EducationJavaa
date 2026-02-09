package lesson5.hm;

import java.util.Scanner;

public class CalculationMethods {

    /**
     * Метод расчета периметра треугольника (с возвратом значения - результата выполнения метода)
     * @param a длина стороны a
     * @param b длина стороны b
     * @param c длина стороны c
     */
    public static int calculateTrianglePerimeter(int a, int b, int c) {
        int perimeter = (a + b + c);
        return perimeter;
    }
    /**
     * Метод расчета периметра квадрата (с возвратом значения - результата выполнения метода)
     * @param a длина стороны a
     * @param b длина стороны b
     * @param c длина стороны c
     * @param d длина стороны d
     */
    public static int calculatePerimeterSquare(int a, int b, int c, int d) {
        int perimeterSquare = (a + b + c + d);
        return perimeterSquare;
    }
    /**
     * Метод расчета периметра круга (с возвратом значения - результата выполнения метода)
     * @param radius радиус круга
     */
    public static double calculatePerimeterCircle(double radius) {
        double perimeterCircle =  2 * Math.PI * radius;
        return perimeterCircle;
    }
    /**
     * Метод расчета периметра трапеции (с возвратом значения - результата выполнения метода)
     * @param a длина стороны a
     * @param b длина стороны b
     * @param c длина стороны c
     * @param d длина стороны d
     */
//    public static int calculatePerimeterTrapezoid (int a, int b, int c, int d) {
//        int perimeterTrapezoid = (a + b + c + d);
//        return perimeterTrapezoid;
//    }
    /**
     * Метод расчета периметра овала (с возвратом значения - результата выполнения метода)
     * @param a длина стороны a
     * @param b длина стороны b
     */
    public static double calculatePerimeterOval(double a, double b) {

        double h = Math.pow((a - b) / (a + b), 2);
        return Math.PI * (a + b) * (1 + (3 * h) / (10 + Math.sqrt(4 - 3 * h)));
    }


//    public static void printResult(String result) {
//        System.out.println(result);
//    }

    public static int calculateAndPrintTrapezoidPerimeter() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите сторону а");
        int a = scanner.nextInt();

        System.out.println("Введите сторону b");
        int b = scanner.nextInt();

        System.out.println("Введите сторону c");
        int c = scanner.nextInt();

        System.out.println("Введите сторону d");
        int d = scanner.nextInt();

        int perimeter = a + b + c + d;
        return perimeter;
       // System.out.println("Периметр трапеции: " + perimeter);

    }


}
