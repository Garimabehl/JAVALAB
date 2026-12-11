
import java.util.*;

class Employee {
    int id;
    String name;
    double salary;

    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public String toString() {
        return id + " " + name + " " + salary;
    }
}

// Functional Interface
@FunctionalInterface
interface Message {
    void display();
}

public class LambdaDemo {
    public static void main(String[] args) {

        ArrayList<Employee> list = new ArrayList<>();

        list.add(new Employee(101, "Garima", 50000));
        list.add(new Employee(102, "Aman", 30000));
        list.add(new Employee(103, "Rahul", 40000));

        // Lambda expression to sort by salary
        list.sort((e1, e2) ->
            Double.compare(e1.salary, e2.salary));

        System.out.println("Employees Sorted by Salary:");

        // Method reference
        list.forEach(System.out::println);

        // Lambda expression
        Message msg = () ->
            System.out.println("Welcome to Java Lambda!");

        msg.display();
    }
}
