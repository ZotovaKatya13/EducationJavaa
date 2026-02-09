package lesson18.consumerExample;

import lesson17.consumerExample.PrintConsumer;

import java.util.List;
import java.util.function.Consumer;

public class ConsumerExample {
    public static void main(String[] args) {
        List<String> years = List.of("1997", "1998", "1999", "2000", "2001", "2002", "2003");
        System.out.println("\nВыведем на консоль только четные года через Consumer");
        PrintYearConsumer printConsumer = new PrintYearConsumer();
        for (String year : years) {
            printConsumer.accept(year);
        }

        System.out.println("\nВыведем на консоль только четные года через анонимный класс Consumer");
        Consumer<String> printConsumer2 = year -> {
            if (year == null) {
                return;
            }

            int parsedYear = Integer.parseInt(year);

            if (parsedYear % 2 == 0) {
                System.out.println(year);
            }
        };
        for (String year : years) {
            printConsumer2.accept(year);
        }
    }
}
