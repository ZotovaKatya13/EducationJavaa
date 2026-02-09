package Lesson3;

public class Array {
    public static void main(String[] args) {

        int[] listGood = new int[10];
        listGood[0] = 1;
        for (int good = 0; good < listGood.length; good++) {
            listGood[good] = good;
            System.out.println(listGood[good]);
        }
        int[] listGood2 = new int[20];
        for (int good = 0; good < listGood.length; good++) {
            listGood2[good] = listGood[good];
        }
        for (int good = listGood.length ; good < listGood2.length; good++) {
            listGood2[good] = good;
        }
        System.out.println("===");
        for (int good = 0; good < listGood2.length; good++) {
            System.out.println(listGood2[good]);
        }
    }
}
