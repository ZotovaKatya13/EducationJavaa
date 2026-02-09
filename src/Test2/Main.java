package Test2;

public class Main {
    public static void main(String[] args) {

        // Создание объекта Санта-Клауса
        SantaClause santaClause = new SantaClause();
        // Создание объекта ребенка по имени Max
        Child max = new Child();
        // Санта получает случайный подарок из мешка
        Gift gift = santaClause.getRandomGift();
        // Ребенку Max назначается полученный подарок
        max.setGift(gift);
        // Вывод подарка Max в консоль
        System.out.println(max.getGift());

        // ожидаемый результат:
    }
}
