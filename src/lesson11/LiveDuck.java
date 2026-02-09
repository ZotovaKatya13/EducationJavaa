package lesson11;

import lesson11.interfaces.Flyable;
import lesson11.interfaces.Quackable;
import lesson11.interfaces.Reproducible;

public class LiveDuck extends Duck implements Quackable, Flyable, Reproducible {

    public LiveDuck(String name) {
        super(name);
    }

    @Override
    public void quack() {
        System.out.println(getName() + " крякает");
    }

    @Override
    public void fly() {
        System.out.println(getName() + " летает");
    }

    @Override
    public void reproduce() {
        System.out.println(getName() + " размножается");
    }

}
