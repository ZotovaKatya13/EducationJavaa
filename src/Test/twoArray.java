package Test;

public class twoArray {
    public static void main(String[] args) {
        int[][] amptyArray = new int[10][10];

        for (int vertical = 0; vertical < amptyArray.length; vertical++) {
            int[] stringArray = amptyArray[vertical];
            for (int horizontal = 0; horizontal < stringArray.length; horizontal++) {
                System.out.print(stringArray[horizontal] + " ");
            }
            System.out.println();
        }
    }
}
