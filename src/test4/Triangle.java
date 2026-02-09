package test4;

class Triangle extends Shape {
    private double base;
    private double height;

    public Triangle(double base, double height) {
        if (base <= 0 || height <= 0) {
            throw new IllegalArgumentException("Основание и высота должны быть положительными числами");
        }
        this.base = base;
        this.height = height;
    }

    public double getBase() {
        return base;
    }

    public double getHeight() {
        return height;
    }

    // ПОЛИМОРФИЗМ: Реализация абстрактного метода для треугольника
    @Override
    public double calculateArea() {
        return 0.5 * base * height;
    }

    @Override
    public void displayInfo() {
        System.out.println("Треугольник с основанием " + base + " и высотой " + height + ":");
        super.displayInfo();
    }
}
