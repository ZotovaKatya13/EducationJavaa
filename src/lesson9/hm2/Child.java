package lesson9.hm2;

public class Child extends Human {

    public Child() {
        super(3);
    }

    @Override
    public void printGifts() {
        System.out.println("Это подарки ребенка: ");
        super.printGifts();
    }
}
