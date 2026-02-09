package Test2;

public class Child {
    private Gift gift;

    // Сеттер - метод для установки значения подарка
    // Принимает строку с названием подарка
    public void setGift(Gift gift) {
        // this.gift ссылается на поле текущего объекта
        // gift - параметр метода
        this.gift = gift;
    }
    // Геттер - метод для получения значения подарка
    public Gift getGift() {
        return gift;
    }
}
