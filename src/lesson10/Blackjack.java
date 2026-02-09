package lesson10;

import java.util.ArrayList;
import java.util.Scanner;

public class Blackjack {
    private Deck deck = new Deck();
    private Dealer dealer = new Dealer();
    private ArrayList<Player> players = new ArrayList<>();

    public void start(int playersQuantity) {
        if (!isValidPlayersQuantity(playersQuantity)) { // проверка на корректное кол-во игроков
            return;
        }
        System.out.println("Приветствуем тебя в игре блек джек");

        createPlayers(playersQuantity);
        dealInitialCards();
        dealAdditionalCards();
        printPlayersPoints();
        determineWinner();
        printAllPlayersWinner();
    }

    // проверка на корректное кол-во игроков
    private boolean isValidPlayersQuantity(int playersQuantity) {
        if (playersQuantity < 1) {
            System.out.println("Нельзя создать игру на " + playersQuantity +
                    " игроков. Укажите количество больше 0.");
            return false;
        }

        if (playersQuantity > 5) {
            System.out.println("Нельзя создать игру на " + playersQuantity +
                    " игроков. Укажите количество менее 6.");
            return false;
        }
        return true;
    }

    // создание игроков
    private void createPlayers(int playersQuantity) {
        Scanner scanner = new Scanner(System.in);
        players.add(dealer);

        for (int playerNumber = 1; playerNumber <= playersQuantity; playerNumber++) {
            System.out.println("Игрок " + playerNumber + ", введите свое имя:");
            String name = scanner.nextLine();
            players.add(new Player(name));
        }
    }

    // раздать всем по 2 карты
    private void dealInitialCards() {
        for (Player player : players) {
            Card card1 = deck.getRandomCard();
            Card card2 = deck.getRandomCard();

            player.addCard(card1);
            player.addCard(card2);
        }
    }

    // раздать все остальные карты
    private void dealAdditionalCards() {
        for (Player player : players) {
            while (player.doYouNeedMoreCards()) {
                Card card = deck.getRandomCard();
                player.addCard(card);
            }
        }
    }

    // напечатать у кого сколько очков
    private void printPlayersPoints() {
        for (Player player : players) {
            System.out.printf("Игрок %s набрал %d очков\n", player.getName(), player.getPoints());
        }
    }

    // определить и объявить победителя
    int maxPoints = 0;

    private void determineWinner() {
        for (Player player : players) {
            int playerPoints = player.getPoints();
            if (playerPoints > maxPoints && playerPoints <= 21) {
                maxPoints = playerPoints;
            }
        }
        //Проверяем, что дилер не набрал максимум очков
        if (dealer.getPoints() == maxPoints) {
            System.out.println("Дилер выиграл");
        }
    }

    // Выводим всех игроков, которые набрали победный максимум (победителей может быть несколько)
    private void printAllPlayersWinner() {
        for (Player player : players) {
            if (player.getPoints() == maxPoints) {
                System.out.printf("Игрок с именем %s победил\n", player.getName());
            }
        }
    }
}

