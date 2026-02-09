package lesson9.hm1;

public class Rectangle extends Shape {
    private final double width;
    private final double height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }

    @Override
    public double calculateArea() {
        return width * height;
//        double area = width * height;
//        System.out.printf("Площадь прямоугольника (%.2f x %.2f): %.2f%n",
//                width, height, area);
    }

    @Override
    public String toString() {
        return String.format("Прямоугольник %.2f x %.2f", width, height);
    }
}
