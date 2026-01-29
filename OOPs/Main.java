class Student {
    int id;
    String name;
    void show() {
        System.out.println("Student Name: "+ id + ", Name: " + name);
    }
}

public class Main {
    public static void main(String[] args) {
        Student student1 = new Student();
        student1.id = 101;
        student1.name = "Alice";
        student1.show();

        Student student2 = new Student();
        student2.id = 67;
        student2.name = "Six-Seven";
        student2.show();
    }
}