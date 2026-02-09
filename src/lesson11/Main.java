package lesson11;

import Lesson3.Array;
import lesson11.interfaces.Quackable;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        LiveDuck liveDuck = new LiveDuck("Живая утка");
        PlushDuck plushDuck = new PlushDuck("Плюшевая утка");
        RubberDuck rubberDuck = new RubberDuck("Резиновая утка");

        ArrayList<Duck> ducks = new ArrayList<>();
        ducks.add(liveDuck);
        ducks.add(plushDuck);
        ducks.add(rubberDuck);

        for (Duck duck : ducks) {
            duck.display();
            duck.swim();

            if (duck instanceof LiveDuck) {
                LiveDuck liveDuckFromArray = (LiveDuck) duck;
                liveDuckFromArray.fly();
                liveDuckFromArray.quack();
                liveDuckFromArray.reproduce();
            }
            if (duck instanceof PlushDuck) {
                PlushDuck plushDuckFromArray = (PlushDuck) duck;
                plushDuckFromArray.quack();
            }
            if (duck instanceof Quackable) {
                Quackable quackableFromArray = (Quackable) duck;
                quackableFromArray.quack();
            }

            System.out.println();
        }
    }
}
