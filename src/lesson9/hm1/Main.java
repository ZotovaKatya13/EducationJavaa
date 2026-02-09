package lesson9.hm1;

public class Main {
    public static void main(String[] args) {
        // Создаем фигуры
        Shape circle = new Circle(5.0);
        Shape rectangle = new Rectangle(5, 20);
        Shape triangle = new Triangle(6, 6);

        System.out.println("=== Вызов calculateArea() ===");
//        circle.calculateArea();
//        rectangle.calculateArea();
//        triangle.calculateArea();
        System.out.println("Площадь круга: " + circle.calculateArea());
        System.out.println("Площадь прямоугольника: " + rectangle.calculateArea());
        System.out.println("Площадь треугольника: " + triangle.calculateArea());

        System.out.println("\n=== Использование массива ===");
        Shape[] shapes = {circle, rectangle, triangle};
        for (Shape shape : shapes) {
//            shape.calculateArea();
            System.out.println(shape + ", площадь: " + shape.calculateArea());
        }

        System.out.println("\n=== Вывод через toString() ===");
        System.out.println(circle);
        System.out.println(rectangle);
        System.out.println(triangle);
    }
}
