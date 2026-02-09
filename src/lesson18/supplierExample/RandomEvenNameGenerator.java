package lesson18.supplierExample;

import java.util.List;
import java.util.Random;
import java.util.function.Supplier;

public class RandomEvenNameGenerator implements Supplier<String> {
    private final List<String> names = List.of("Alex", "Bob", "Catherine", "Dmitry", "Elena", "Fedor");
    private final Random random = new Random();

    @Override
    public String get() {
        String randomName = names.get(random.nextInt(names.size()));
        return randomName;
    }
}
