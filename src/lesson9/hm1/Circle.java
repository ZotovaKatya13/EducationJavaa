package lesson9.hm1;

public class Circle extends Shape {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
//        double area = Math.PI * radius * radius;
//        System.out.printf("Площадь круга (радиус=%.2f): %.2f%n", radius, area);
    }

    @Override
    public String toString() {
        return String.format("Круг с радиусом %.2f", radius);
    }
}
