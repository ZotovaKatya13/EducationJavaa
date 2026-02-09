package lesson18.functionExample;

import java.util.Objects;

public class ShortCoin {
    private int year;
    private Double diameter;

    public ShortCoin(int year, double diameter) {
        this.year = year;
        this.diameter = diameter;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public Double getDiameter() {
        return diameter;
    }

    public void setDiameter(Double diameter) {
        this.diameter = diameter;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ShortCoin shortCoin = (ShortCoin) o;
        return year == shortCoin.year && Objects.equals(diameter, shortCoin.diameter);
    }

    @Override
    public int hashCode() {
        return Objects.hash(year, diameter);
    }

    @Override
    public String toString() {
        return "ShortCoin{" +
                "year=" + year +
                ", diameter=" + diameter +
                '}';
    }
}
