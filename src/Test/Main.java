package Test;

public class Main {
    public static void main(String[] args) {
//        Methods.calculateSum(5, 10);
//        //
//        int result = Methods.calculateSum2(11, 11);
//        System.out.println("Сумма чисел " + result);
//        //
//        boolean result2 = Methods.isTriangle(5, 6, 7);
//        System.out.println(result2);
//        //
//        int[] arr = {10, 20, 30, 40};
//        double avg = Methods.calculateAverage(arr);
//        System.out.println(avg);
//        //
//        int[] array = {1, 2, 3, 4, 5};
//        int num = Methods.calculateMax(array);
//        System.out.println(num);

        Order order1 = new Order();
        Order order2 = new Order();

        Employee dima = new Employee("Дмитрий", 1234);
        dima.printInfo();

        order1.addProducts(54, 1000);
        order1.addProducts(600, 2000);
        System.out.println(order1.getProductsCount());
        System.out.println(order1.getTotalCost());

        order2.addProducts(45, 3000);
        order2.addProducts(60, 4000);
        System.out.println(order2.getProductsCount());
        System.out.println(order2.getTotalCost());
    }
}
