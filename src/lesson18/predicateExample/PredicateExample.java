package lesson18.predicateExample;

import java.util.Collections;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class PredicateExample {
    public static void main(String[] args) {
        List<String> years = List.of("1997", "1998", "1999", "2000", "2001", "2002", "2003");
        System.out.println("Вывести года начинающиеся с 199 с помощью предиката");
        YearsValidationPredicate predicate = new YearsValidationPredicate();
        for (String year : years) {
            if (predicate.test(year)) {
                System.out.println(year);
            }
        }

        System.out.println("\nРеализуем то же самое с помощью анонимного класса");
        Predicate<String> predicate2 = year -> {
            if (year == null) {
                return false;
            }
            if (year.contains("199")) {
                return true;
            }
            if (year.contains("200")) {
                return false;
            }
            return true;
        };

        for (String year : years) {
            if (predicate2.test(year)) {
                System.out.println(year);
            }
        }

        System.out.println("\nА теперь напечатаем в консоль все года начинающиеся с 200");
        Predicate<String> predicate3 = year -> year != null && year.contains("200");
        for (String year : years) {
            if (predicate3.test(year)) {
                System.out.println(year);
            }
        }
    }
}


