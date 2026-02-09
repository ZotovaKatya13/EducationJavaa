package lesson18.unaryOperatorExample;

import java.util.Scanner;
import java.util.function.UnaryOperator;

public class UnaryOperatorExample {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите почту:");
        String userMail = scanner.nextLine();

        System.out.println("Введите пароль:");
        String userQwerty = scanner.nextLine();

        String input = userMail + " " + userQwerty;

        System.out.println("Реализация через отдельный класс UnaryOperator");
        UnaryOperator<String> authClass = new Authorization();
        System.out.println("Отдельный класс: " + authClass.apply(input));

        System.out.println("Реализация через анонимный класс UnaryOperator");
        UnaryOperator<String> authAnonymous = new UnaryOperator<>() {
            @Override
            public String apply(String s) {
                return "Авторизация через анонимный класс: " + s;
            }
        };
        System.out.println(authAnonymous.apply(input));
    }
}