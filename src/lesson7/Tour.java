package lesson7;

import java.util.Objects;

public class Tour {
    private final String country;
    private final String city;
    private String transfer;
    private int days;
    private int price;
    private int stars;
    private String food;


    public Tour(final String country, final String city, String transfer, int days, int price, int stars, String food) {
        this.country = country;
        this.city = city;
        this.transfer = transfer;
        this.days = days;
        this.price = price;
        this.stars = stars;
        this.food = food;
    }

    public String getCountry() {
        return country;
    }

    public String getCity() {
        return city;
    }

    public String getTransfer() {
        return transfer;
    }

    public int getDays() {
        return days;
    }

    public String getFood() {
        return food;
    }

    public int getStars() {
        return stars;
    }

    public int getPrice() {
        return price;
    }


    public void setTransfer(String transfer) {
        this.transfer = transfer;
    }

    public void setDays(int days) {
        this.days = days;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public void setStars(int stars) {
        this.stars = stars;
    }

    public void setEat(String food) {
        this.food = food;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Tour tour = (Tour) o;
        return days == tour.days && price == tour.price && stars == tour.stars && food == tour.food && Objects.equals(country, tour.country) && Objects.equals(city, tour.city) && Objects.equals(transfer, tour.transfer);
    }

    @Override
    public int hashCode() {
        return Objects.hash(country, city, transfer, days, price, stars, food);
    }

    @Override
    public String toString() {
        return String.format("Тур в %s, %s. Транспорт: %s, количество дней: %d, цена тура: %d, количество звезд: %d, +" +
                "питание: %s", country, city, transfer, days, price, stars, food);
    }
}

