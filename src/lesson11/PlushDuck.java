package lesson11;

import lesson11.interfaces.Quackable;


public class PlushDuck extends Duck implements Quackable {
    public PlushDuck(String name) {
        super(name);
    }

    @Override
    public void quack() {
        System.out.println(getName() + " крякает");
    }
}
