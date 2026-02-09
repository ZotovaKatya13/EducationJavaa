package lesson7;

import java.util.Scanner;

public class CheapTripController {

    private ChipTripDB db = new ChipTripDB();

    public void start() {
        while (true) {
            System.out.println("Добрый день! Я ваш персональный гид.");
            System.out.println("выберите фильтр, по которому вы будете искать туры.");
            System.out.println("1 - поиск туров по стране.");
            System.out.println("2 - поиск туров по городу.");
            System.out.println("3 - поиск туров по цене.");
            System.out.println("4 - поиск по цене и звездности.");
            System.out.println("5 - просмотр всех туров.");

            Scanner scanner = new Scanner(System.in);
            int userChoice = scanner.nextInt();
            scanner.nextLine();

            if (userChoice != 0) {
                if (userChoice == 1) {
                    System.out.println("Введите страну, куда вы хотите поехать?");
                    String country = scanner.nextLine();
                    db.searchByCountry(country);

                } else if (userChoice == 2) {
                    System.out.println("Введите город, куда вы хотите поехать.");
                    String city = scanner.nextLine();
                    db.searchCity(city);

                } else if (userChoice == 3) {
                    System.out.println("Укажите ваш бюджет.");
                    int from = scanner.nextInt();
                    int to = scanner.nextInt();
                    db.searchByPrice(from, to);

                } else if (userChoice == 4) {
                    System.out.println("Укажите ваш бюджет и звездность отеля.");
                    System.out.println("Введите от:");
                    int from = scanner.nextInt();
                    System.out.println("Введите до");
                    int to = scanner.nextInt();
                    System.out.println("Введите желаемую звездность отелю от 1 до 5:");
                    int stars = scanner.nextInt();
                    db.searchByPriceAndStars(from, to, stars);

                } else if (userChoice == 5) {
                    db.allTour();
                } else {
                    System.out.println("Такого пункта в меню пока нет");
                }
                break;
            }
            System.out.println("Спасибо, что воспользовались программой!");
            System.out.println();
        }
    }
}
