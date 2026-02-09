package Test3;

public class Arithmetic {

    private int a;
    private int b;

    public Arithmetic (int a, int b) {
        this.a = a;
        this.b = b;
    }
    public void sumNumber () {
       int sum = a + b;
        System.out.println(sum);
    }
    public void proizvedenieNumber() {
        int proizvedenie = a * b;
        System.out.println(proizvedenie);
    }
    public void maxNumber () {
        int max = a > b ? a : b;
        System.out.println(max);
    }
    public void minNumber () {
        int min = a < b ? a : b;
        System.out.println(min);
    }
}
