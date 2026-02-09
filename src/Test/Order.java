package Test;

public class Order {

   private int count = 0;
   private int totalCost = 0;



    public void addProducts(int product,  int cost) {
       count = count + product;
       totalCost = totalCost + cost;
   }
   public int getProductsCount() {
       return count;
   }

   public int getTotalCost() {
        return totalCost;
   }
}
