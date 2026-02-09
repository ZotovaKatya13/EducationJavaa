package test4;

class Circle extends Shape {
    private double radius;

    // 4. ИНКАПСУЛЯЦИЯ: Приватное поле с публичным геттером
    public Circle(double radius) {
        if (radius <= 0) {
            throw new IllegalArgumentException("Радиус должен быть положительным числом");
        }
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    // 5. ПОЛИМОРФИЗМ: Реализация абстрактного метода для круга
    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public void displayInfo() {
        System.out.println("Круг с радиусом " + radius + ":");
        super.displayInfo();
    }
}
