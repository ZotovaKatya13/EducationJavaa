package Test;

public class Employee {
    private String name;
    private String email = "не задан";
    private int phone;

    public Employee(String name, String email) {
        this.name = name;
        this.email = email;
    }
    public Employee(String name, int phone) {
        this.name = name;
        this.phone = phone;
    }
    public Employee (String name, int phone, String email) {
        this.name = name;
        this.phone = phone;
        this.email = email;
    }

    public void printInfo(){
        System.out.println(phone + " " + name + " " + email);


    }
}
