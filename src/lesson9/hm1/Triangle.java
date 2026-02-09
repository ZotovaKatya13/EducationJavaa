package lesson9.hm1;

public class Triangle extends Shape {
    private final double base;
    private final double height;


    public Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    public double getA() {
        return base;
    }

    public double getB() {
        return height;
    }

    @Override
    public double calculateArea() {
        // Формула Герона
        return 0.5 * base * height;

       // System.out.printf("Площадь треугольника (%.2f, %.2f, %.2f): %.2f%n",
       //         a, b, c, area);
    }

    @Override
    public String toString() {
        return String.format("Треугольник со сторонами %.2f, %.2f", base, height);
    }
}