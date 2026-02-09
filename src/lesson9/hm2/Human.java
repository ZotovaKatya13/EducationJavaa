package lesson9.hm2;

public abstract class Human {

    private Gift[] giftArray;
    private int count = 0;

    public Human(int giftArraySize) {
        giftArray = new Gift[giftArraySize];
    }

    public void addGift(Gift gift) {
        if (count >= giftArray.length) {
            return;
        }
        giftArray[count] = gift;
        count++;
    }

    // цикл перебирает все подарки и выводит их в консоль
    public void printGifts() {
        for (Gift gift : giftArray) {

            if (gift != null) {
                System.out.println(gift);
            }
        }

    }
}
