package test4;


    abstract class Shape {
        // Абстрактный метод для вычисления площади (принуждает наследников реализовать его)
        public abstract double calculateArea();

        // 2. ИНКАПСУЛЯЦИЯ: Общий метод для всех фигур, скрывающий детали реализации
        public void displayInfo() {
            System.out.println("Площадь фигуры: " + String.format("%.2f", calculateArea()));

    }
}
