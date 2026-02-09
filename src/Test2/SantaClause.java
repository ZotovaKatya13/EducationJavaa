package Test2;

import java.util.Random;

public class SantaClause {
    // Приватное поле - мешок с подарками
    private Bag bag = new Bag();
    // Метод для получения случайного подарка
    public Gift getRandomGift() {
        Random random = new Random();
        // Генерация случайного числа от 0 до (длина массива - 1)
        // bag.getAllGifts().length возвращает количество подарков (4)
        int randomInt = random.nextInt(bag.getAllGifts().length);
        // Получение подарка по случайному индексу из мешка
        return bag.getGiftByIndex(randomInt);
    }
}
