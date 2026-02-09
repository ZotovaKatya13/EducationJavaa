package test4;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Демонстрация принципов ООП ===\n");

        // СОЗДАНИЕ ОБЪЕКТОВ
        Shape circle = new Circle(5.0);
        Shape rectangle = new Rectangle(4.0, 6.0);
        Shape triangle = new Triangle(3.0, 4.0);

        // 7. ПОЛИМОРФИЗМ: Работа с объектами через общий интерфейс Shape
        List<Shape> shapes = new ArrayList<>();
        shapes.add(circle);
        shapes.add(rectangle);
        shapes.add(triangle);

        // ВЫВОД ИНФОРМАЦИИ О ВСЕХ ФИГУРАХ
        System.out.println("Информация о всех фигурах:");
        for (Shape shape : shapes) {
            shape.displayInfo(); // Полиморфный вызов
            System.out.println();
        }

        // ВЫЧИСЛЕНИЕ ОБЩЕЙ ПЛОЩАДИ ВСЕХ ФИГУР
        System.out.println("Общая площадь всех фигур:");
        double totalArea = calculateTotalArea(shapes);
        System.out.println("Суммарная площадь: " + String.format("%.2f", totalArea));

        // РАБОТА С КОНКРЕТНЫМИ ТИПАМИ
        System.out.println("\nДополнительная информация о конкретных фигурах:");
        if (circle instanceof Circle) {
            Circle c = (Circle) circle;
            System.out.println("Диаметр круга: " + (2 * c.getRadius()));
        }
    }

    // 8. ИНКАПСУЛЯЦИЯ: Метод работает с абстракцией, не зная о конкретных типах
    private static double calculateTotalArea(List<Shape> shapes) {
        double total = 0;
        for (Shape shape : shapes) {
            total += shape.calculateArea(); // Полиморфный вызов
        }
        return total;

}
}
