package lesson6;

public class Main {
    public static void main(String[] args) {
        Student student1 = new Student("Алиса", 21, 4, "123-123-121 00");
        student1.tryToMee();
        student1.toStudy();
        Student student2 = new Student("Олег", 20, 3, "456-789-111 00");
        student2.tryToMee();
        student2.toStudy();
        Student student3 = new Student("Алиса", 21, 4, "123-123-121 00");

        student1.setAge(22);
        student1.setCourse(5);

        System.out.println("Студент по имени " + student1.getName() + " поступил(а) в институт");
        // переопределили объект в строку
        System.out.println(student1);
        System.out.println(student2);
        Object o = new Object(); // com + B
        System.out.println(student1.equals(student3));
    }
}
