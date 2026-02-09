package lesson15.hm;


import java.util.Comparator;

public class SortByDiameterComparator implements Comparator<Coin> {
    @Override
    public int compare(Coin o1, Coin o2) {
        // сначала сортируем по диаметру по убыванию
        if (o1.getDiameter() != o2.getDiameter()) {
            return Double.compare(o2.getDiameter(), o1.getDiameter());
        }
        // затем сортируем по году по возрастанию
        if (o1.getYear() != o2.getYear()) {
            return o1.getYear() - o2.getYear();
        }
        // затем сортируем по металлу по возрастанию (от А до Я)
        if (!o1.getMetalName().equalsIgnoreCase(o2.getMetalName())) {
            return o1.getMetalName().compareToIgnoreCase(o2.getMetalName());
        }
        // затем сортируем по номиналу по возрастанию
        if (o1.getNominal() != o2.getNominal()) {
            return o1.getNominal() - o2.getNominal();
        }
        return 0;
    }
}
