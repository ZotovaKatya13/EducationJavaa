package lesson11;

import lesson11.interfaces.Swimable;

public abstract class Duck implements Swimable { // можно ли убрать Swimable и не переопределять метод?
    private final String name;

    public Duck(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public void swim() {
        System.out.println(name + " плывет по воде");
    }

    public void display() {
        System.out.println("Я утка: " + name);
    }
}
