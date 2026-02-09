package lesson18.functionExample;

import lesson15.Coin;

import java.util.function.Function;

public class FunctionExample {
    public static void main(String[] args) {
        //Мы отправляем монеты транспортной компанией и заказчику предоставляем только нужну информацию о монете
        Coin coin = new Coin(5, 1999, "Золото", 2.5);
        System.out.println(coin);

        System.out.println("Реализация через отдельный класс function");
        ShortCoin shortCoin = new CoinMapper().apply(coin);
        System.out.println(shortCoin);

        System.out.println("Реализация анонимного класса function");
        Function<Coin, ShortCoin> anonymousFunction = new Function<>() {
            @Override
            public ShortCoin apply(Coin coin) {
                return new ShortCoin(coin.getYear(), coin.getDiameter());
            }
        };
        ShortCoin shortCoin2 = anonymousFunction.apply(coin);
        System.out.println("Анонимный класс: " + shortCoin2);
    }
}
