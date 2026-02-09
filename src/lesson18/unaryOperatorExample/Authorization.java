package lesson18.unaryOperatorExample;

import java.util.function.UnaryOperator;

public class Authorization implements UnaryOperator<String> {
    @Override
    public String apply(String input) {
        return "Авторизация: " + input;
    }
}
