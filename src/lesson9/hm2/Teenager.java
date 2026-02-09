package lesson9.hm2;

public class Teenager extends Human {
    public Teenager() {
        super(5);
    }

    @Override
    public void printGifts() {
        System.out.println("Это подарки тинейджера: ");
        super.printGifts();
    }
}
