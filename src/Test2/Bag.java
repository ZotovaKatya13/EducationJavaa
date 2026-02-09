package Test2;

public class Bag {

    // Задача: создать отдельый класс Gift и хранить тут не String а Gift
    private Gift[] bagWithGifts = {
            new Gift("Автомобиль"),  // Создаем объект Gift
            new Gift("Квартира"),    // вместо строки
            new Gift("Телефон"),
            new Gift("Ноутбук")
    };
    // возвращает массив со всеми подарками
    public Gift[] getAllGifts() {
        return bagWithGifts;
    }
    // возвращает подарок из массива по индексу
    public Gift getGiftByIndex(int index) {
        return bagWithGifts[index];
    }

}
