package lesson18.consumerExample;

import java.util.function.Consumer;

public class PrintYearConsumer implements Consumer<String> {

    @Override
    public void accept(String year) {
        if (year == null) {
            return;
        }

        int parsedYear = Integer.parseInt(year);

        if (parsedYear % 2 == 0) {
            System.out.println(year);
        }
    }
}


