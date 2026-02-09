package lesson12.hm;

public class typeConversion {
    public static void main(String[] args) {
        System.out.println("Задание 3: Создайте программу, которая демонстрирует работу с классами-обёртками. Программа должна выполнять следующее:\n" +
                "\n" +
                "Создать объект класса Integer с помощью конструктора и методом valueOf().\n" +
                "Использовать метод equals() для сравнения двух объектов Integer.\n" +
                "Применить метод parseInt() для преобразования строки в целое число.\n");
        Integer int1 = new Integer(100);
        Integer int2 = Integer.valueOf(100);

        if (int1.equals(int2)) {
            System.out.println("int1 и int2 равны");
        } else {
            System.out.println("int1 и int2 не равны");
        }

        String numberStr = "250";
        int parsedNumber = Integer.parseInt(numberStr);

        System.out.println("Результат: " + parsedNumber);
    }
}
