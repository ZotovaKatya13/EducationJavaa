package lesson7;

public class ChipTripDB {
    private Tour[] tours = { // поле класса
            new Tour("Турция", "Стамбул", "Самолет", 5, 100_000, 3, "Все включено"),
            new Tour("Турция", "Анталия", "Самолет", 7, 150_000, 5, "Только завтрак"),
            new Tour("Тайланд", "Бангкок", "Самолет", 4, 400_000, 4, "только завтрак"),
            new Tour("Египет", "Александрия", "Самолет, Автобус", 10, 200_000, 5, "Все включено"),
            new Tour("Испания", "Мадрид", "Самолет", 5, 120_000, 2, "не включено"),
            new Tour("Испания", "Барселона", "Самолет", 10, 200_000, 3, "только завтрак"),
            new Tour("Италия", "Рим", "Автобус", 12, 150_000, 3, "только завтрак"),
    };

    public void searchByCountry(String country) {
        for (Tour tour : tours) {
            if (tour.getCountry().equalsIgnoreCase(country)) { // если tour из массива схож с введенной страной // equalsIgnoreCase игнорирует регистр
                System.out.println(tour);            // то выводим этот тур
            }
        }
    }

    public void searchByPrice(int from, int to) {
        for (Tour tour : tours) {
            int tourPrice = tour.getPrice();
            if (tourPrice >= from && tourPrice <= to) {
                System.out.println(tour);
            }
        }
    }

    public void searchCity(String city) {
        for (Tour tour : tours) {
            if (tour.getCity().equalsIgnoreCase(city)) {
                System.out.println(tour);
            }
        }
    }

    public void allTour() {
        for (Tour tour : tours) {
            System.out.println(tour);
        }
    }

    public void searchByPriceAndStars(int from, int to, int stars) {
        for (Tour tour : tours) {
            int tourPrice = tour.getPrice();
            if (tourPrice >= from && tourPrice <= to && tour.getStars() == stars) {
                System.out.println(tour);
            }
        }
    }
}

