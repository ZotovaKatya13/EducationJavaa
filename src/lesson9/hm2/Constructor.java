package lesson9.hm2;

public class Constructor extends Gift {
    private int pieces;

    public Constructor(String name, double price, String recipient, int pieces) {
        super(name, price, recipient); // вызываем конструктор родителя
        this.pieces = pieces;
    }

    // Переопределяем метод родителя
    @Override
    public void open() {
        System.out.println("Собираем конструктор '" + getName() + "'!");
    }

    // Индивидуальный метод
    public void build() {
        System.out.println("Из " + pieces + " деталей можно собрать всё что угодно!");
    }
}
