package lesson9.hm2;

public class Candy extends Gift {
    private int count;

    public Candy(String name, double price, String recipient, int count) {
        super(name, price, recipient);
        this.count = count;
    }

    // Переопределяем метод родителя
    @Override
    public void open() {
        System.out.println("Открываем коробку конфет '" + getName() + "'");
    }

    // Индивидуальный метод
    public void eat() {
        System.out.println("Съедаем одну из " + count + " конфет. Вкусно!");
    }
}
