package lesson9.hm2;

public class Book extends Gift{
    private String author;

    public Book(String name, double price, String recipient, String author) {
        super(name, price, recipient);
        this.author = author;
    }

    // Переопределяем метод родителя
    @Override
    public void open() {
        System.out.println("Начинаем читать книгу '" + getName() + "'");
    }

    // Индивидуальный метод
    public void read() {
        System.out.println("Книга написана автором: " + author);
    }
}
