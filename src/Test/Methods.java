package Test;

public class Methods {
    public static void calculateSum(int a, int b) {
        int result = a + b;
        System.out.println("Сумма чисел " + result);
    }
    public static int calculateSum2(int a, int b) {
        int result = a + b;
        return result;
    }
    public static boolean isTriangle(int a, int b, int c) {

        return a + b > c && a + c > b && b + c > a;
    }
    public static double calculateAverage(int[] Array){

        int sum = 0;

        for (int i = 0; i < Array.length; i++) {
            sum += Array[i];
        }

        return (double) sum / Array.length;
        }
    public static int calculateMax(int[] Array) {
        int max = Array[0];
        for (int i = 1; i < Array.length; i++) {
            if (max < Array[i]) {
                max = Array[i];
            }
        }
        return max;
    }
}
