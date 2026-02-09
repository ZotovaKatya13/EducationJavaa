package Test;

import java.util.Scanner;

public class SkillboxMetod2 {
    public static void main(String[] args) {
        System.out.println("Введите число");
        Scanner value = new Scanner(System.in);
        square(value.nextDouble());
    }

    public static void square(Double value){
      System.out.println(value * value);

    }

}
