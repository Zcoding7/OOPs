class Employee {
    int empno;
    String name;
    float sal;

    Employee(){
        empno = 101;
        name = "John Doe";
        sal = 5000f;
    }

    void display() {
        System.out.println( + empno + " | " + name + " | " + sal);
    }
}
public class OOP {
    public static void main(String[] args) {
        Employee emp1 = new Employee();
        Employee emp2 = new Employee();
        Employee emp3 = new Employee();
        
        emp1.display();
        emp2.display();
        emp3.display();
    }
}