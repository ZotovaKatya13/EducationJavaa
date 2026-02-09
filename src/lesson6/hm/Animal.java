package lesson6.hm;

import java.util.Objects;

public class Animal {

    private int height;
    private int weight;
    private String favoriteFood;
    private final String name;
    private final String color;
    private final int numberOfPaws;

    public Animal(final String name, final String color, final int numberOfPaws, int height, int weight, String favoriteFood) {
        this.name = name;
        this.color = color;
        this.numberOfPaws = numberOfPaws;
        this.height = height;
        this.weight = weight;
        this.favoriteFood = favoriteFood;
    }

    public void tryToMeet() {
        System.out.println("Привет! Меня зовут: " + name);
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }

    public void setFavoriteFood(String favoriteFood) {
        this.favoriteFood = favoriteFood;
    }

    public String getName() {
        return name;
    }

    public int getHeight() {
        return height;
    }

    public int getWeight() {
        return weight;
    }

    public String getFavoriteFood() {
        return favoriteFood;
    }

    public String getColor() {
        return color;
    }

    public int getNumberOfPaws() {
        return numberOfPaws;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Animal animals = (Animal) o;
        return height == animals.height && weight == animals.weight && Objects.equals(name, animals.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(height, weight, name);
    }

    @Override
    public String toString() {
        return "Меня зовут " + name + ", мой рост " + height + "см, мой вес " + weight + "кг, мой цвет " + color +
                ", у меня " + numberOfPaws + " лапки" + ", моя любимая еда - " + favoriteFood;
    }
}
