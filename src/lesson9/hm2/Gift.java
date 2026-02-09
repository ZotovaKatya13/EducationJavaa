package lesson9.hm2;

public abstract class Gift {
    private String name;
    private double price;
    private String recipient;

    public Gift(String name, double price, String recipient) {
        this.name = name;
        this.price = price;
        this.recipient = recipient;
    }

    // Общий метод для всех подарков
    public void open() {
    }

    // Общий метод
    public void showInfo() {
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }
    public String getRecipient() {
        return recipient;
    }

    @Override
    public String toString() {
        return String.format("Подарок %s, стоимостью %.2f рублей, для ребенка %s", name, price, recipient);
    }
}
