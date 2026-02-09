package lesson8;

public class Main {
    public static void main(String[] args) {
        System.out.println("1 задание");
        String string = "This is a string";
        char[] chars = string.toCharArray();
        int arraySize = chars.length;
        System.out.println(arraySize);

        System.out.println("2 ЗАДАНИЕ");
        System.out.println("1, 2, 3");

        System.out.println("3 ЗАДАНИЕ");
        System.out.println("5");

        System.out.println("4 ЗАДАНИЕ");
        System.out.println("7.0, 5 , false");

        System.out.println("5 ЗАДАНИЕ");
        System.out.println("1,3");

        System.out.println("6 ЗАДАНИЕ");
        System.out.println("2, 3");

        System.out.println("7 ЗАДАНИЕ");
        System.out.println("0.0");

        System.out.println("8 ЗАДАНИЕ");
        System.out.println("1, 5");

        System.out.println("9 ЗАДАНИЕ");
        System.out.println("true, false, true");

        boolean i = true;
        boolean j = !i;
        i = !j;
        boolean k = !i || !j;
        boolean o = i && k;
        if(o){
            i = !j;
        }
        System.out.println(i + " " + j + " " + k);

        System.out.println("10 ЗАДАНИЕ");
        System.out.println("3");
    }
}