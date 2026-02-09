package lesson9.hm2;

import lesson9.Bird;
import lesson9.Cat;
import lesson9.Dog;

public class Main {
    public static void main(String[] args) {

        Constructor constructor = new Constructor("Лего", 5000.0, "Ваня", 1000);
        constructor.open();
        constructor.showInfo();
        constructor.build();
        System.out.println(constructor + "\n");

        Candy candy = new Candy("Киндер", 4000, "Маша", 10);
        candy.open();
        candy.showInfo();
        candy.eat();
        System.out.println(candy + "\n");

        Book book = new Book ("Гарри Поттер", 1000, "Миша", "Дж. Роулинг");
        book.open();
        book.showInfo();
        book.read();
        System.out.println(book + "\n");

        Human max = new Child();
        Human tom = new Teenager();

        max.addGift(constructor);
        tom.addGift(book);
        tom.addGift(candy);

        max.printGifts();
        tom.printGifts();

        System.out.println("Работаем с подарками пакетно");
        Gift[] gifts = {constructor, book, candy};
        for (Gift gift : gifts) {
            System.out.println(gift + "\n");
            gift.open();
            gift.showInfo();
            System.out.println();

            if (gift instanceof Constructor) {
                Constructor constructorFromArray = (Constructor) gift;
                constructorFromArray.build();
               // ((Constructor) gift).build();
            }

            if (gift instanceof Candy) {
                Candy candyFromArray = (Candy) gift;
                candyFromArray.eat();
            }

            if (gift instanceof Book) {
                Book bookFromArray = (Book) gift;
                bookFromArray.read();
            }
        }
    }
}