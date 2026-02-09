package lesson15.hm;

import lesson15.hm.Coin;


import java.util.Comparator;
import java.util.Set;
import java.util.TreeSet;

public class Main {
    public static void main(String[] args) {
        Coin coin1 = new Coin(5, 1999, "Золото", 2.5);
        Coin coin2 = new Coin(5, 1999, "Золото", 2.5);
        Coin coin3 = new Coin(10, 1990, "Золото", 2.5);
        Coin coin4 = new Coin(50, 1899, "Олово", 5);
        Coin coin5 = new Coin(5, 1869, "Серебро", 10);
        Coin coin6 = new Coin(5, 1869, "Палладий", 10);
        Coin coin7 = new Coin(7, 1869, "Палладий", 15);

        System.out.println("\nСортировка в виде отдельного класса компаратора:\n");
        Set<Coin> coins = new TreeSet<>(new SortByDiameterComparator());
        coins.add(coin1);
        coins.add(coin2);
        coins.add(coin3);
        coins.add(coin4);
        coins.add(coin5);
        coins.add(coin6);
        coins.add(coin7);

        for (Coin coin : coins) {
            System.out.println(coin);
        }

        System.out.println("\nСортировка с использованием анонимного класса:\n");
        Set<Coin> coins2 = new TreeSet<>(new Comparator<Coin>() {
            @Override
            public int compare(Coin o1, Coin o2) {
                // сортируем по металлу по алфавиту от Я до А по убыванию
                if (!o1.getMetalName().equalsIgnoreCase(o2.getMetalName())) {
                    return o2.getMetalName().compareToIgnoreCase(o1.getMetalName());
                }
                // потом сортируем по номиналу по убыванию
                if (o1.getNominal() != o2.getNominal()) {
                    return o2.getNominal() - o1.getNominal();
                }
                // потом сортируем по диаметру по возрастанию
                if (o1.getDiameter() != o2.getDiameter()) {
                    return Double.compare(o1.getDiameter(), o2.getDiameter());
                }
                return 0;
            }
        });
        coins2.addAll(coins);

        for (Coin coin : coins2) {
            System.out.println(coin);
        }
    }
}
