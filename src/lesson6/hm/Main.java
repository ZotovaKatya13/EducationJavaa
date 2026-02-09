package lesson6.hm;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== СОЗДАНИЕ ЖИВОТНЫХ ===\n");
        Animal giraffe = new Animal("Мелман", "Оранжевый", 4, 400, 550, "Молоко");
        giraffe.tryToMeet();
        Animal lion = new Animal("Алекс", "Оранжевый", 4, 140, 150, "Молоко");
        lion.tryToMeet();
        Animal zebra = new Animal("Алекс", "Оранжевый", 4, 140, 150, "Молоко");
        zebra.tryToMeet();
        //giraffe.equals(giraffe);

        System.out.println(giraffe.getClass());

        System.out.println("\n=== ЖИВОТНЫЕ СООБЩАЮТ О СВОИХ ПАРАМЕТРАХ ===\n");
        System.out.println("Данные жирафа:");
        System.out.println("Имя: " + giraffe.getName());
        System.out.println("Рост: " + giraffe.getHeight());
        System.out.println("Вес: " + giraffe.getWeight());
        System.out.println("Цвет: " + giraffe.getColor());
        System.out.println("Лапы: " + giraffe.getNumberOfPaws());
        System.out.println("Еда: " + giraffe.getFavoriteFood());
        System.out.println();

        System.out.println("Данные льва:");
        System.out.println("Имя: " + lion.getName());
        System.out.println("Рост: " + lion.getHeight());
        System.out.println("Вес: " + lion.getWeight());
        System.out.println("Цвет: " + lion.getColor());
        System.out.println("Лапы: " + lion.getNumberOfPaws());
        System.out.println("Еда: " + lion.getFavoriteFood());
        System.out.println();

        System.out.println("Данные зебры:");
        System.out.println("Имя: " + zebra.getName());
        System.out.println("Рост: " + zebra.getHeight());
        System.out.println("Вес: " + zebra.getWeight());
        System.out.println("Цвет: " + zebra.getColor());
        System.out.println("Лапы: " + zebra.getNumberOfPaws());
        System.out.println("Еда: " + zebra.getFavoriteFood());


        System.out.println("\n=== ИЗМЕНЕНИЕ ДОСТУПНЫХ ПАРАМЕТРОВ ===\n");
        System.out.println("Меняем у жирафа: рост, вес и любимое блюдо");
        giraffe.setHeight(450);
        giraffe.setWeight(600);
        giraffe.setFavoriteFood("Листья травы");

        System.out.println("Выводим актуальные данные первого животного:");
        System.out.println("Новый рост: " + giraffe.getHeight());
        System.out.println("Новый вес: " + giraffe.getWeight());
        System.out.println("Новое блюдо: " + giraffe.getFavoriteFood());
        System.out.println();

        System.out.println("Итоговые сведения о всех животных:");
        System.out.println(giraffe);
        System.out.println(lion);
        System.out.println(zebra);

        System.out.println("\n=== СРАВНЕНИЕ ЖИВОТНЫХ ===\n");
        System.out.println("Сравнение близнецов: льва и зебры");
        System.out.println(lion.equals(zebra));
        System.out.println("Сравнение жирафа и льва");
        System.out.println(giraffe.equals(lion));
        System.out.println("Сравнение жирафа и зебры");
        System.out.println(giraffe.equals(zebra));
    }
}
