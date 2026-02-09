package Test;

public class Cycle2 {
   // public static int main(String[] args) {

        public static int digitalRoot(int n) {
            while (n > 9) {             // пока число не однозначное
                int sum = 0;
                while (n > 0) {         // считаем сумму цифр
                    sum += n % 10;
                    n /= 10;
                }
                n = sum;                // обновляем число
            }
            return n;
        }

    }



