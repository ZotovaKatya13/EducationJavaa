package Test;

public class SkillboxMetod {
    private static String items = "";

    public static void main(String[] args) {
        add("Колбаса", 500);
        print("Содержимое корзины");
        clear();
        print("Содержимое корзины");
    }




    public static void add(String name, int price) {
        items = items + name + " " + price;
    }
    public static void clear(){
    items = "";
    }
    public static void print(String title){
        System.out.println(title);
        if(items.isEmpty()){
            System.out.println("Корзина пуста");
        } else {
            System.out.println(items);
        }
    }
}
