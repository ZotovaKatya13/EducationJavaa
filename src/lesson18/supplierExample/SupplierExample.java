package lesson18.supplierExample;

import java.util.List;
import java.util.Random;
import java.util.function.Supplier;

public class SupplierExample {
    public static void main(String[] args) {
        List<String> names = List.of("Alex", "Bob", "Catherine", "Dmitry", "Elena", "Fedor");
        System.out.println("Сгенерируем случайное имя из списка c использованием supplier");
        RandomEvenNameGenerator generator = new RandomEvenNameGenerator();
        System.out.println(generator.get());
        final Random random = new Random();

        System.out.println("\nСгенерируем случайное имя из списка через анонимный класс supplier");
        Supplier<String> anonymousSupplier = new Supplier<String>() {
            private final Random random = new Random();

            @Override
            public String get() {
                String randomName = names.get(random.nextInt(names.size()));
                return randomName;
            }
        };
        System.out.println("Имя из анонимного класса: " + anonymousSupplier.get());
    }
}
