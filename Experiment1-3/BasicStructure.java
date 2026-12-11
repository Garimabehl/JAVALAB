
import java.util.Scanner;

public class BasicStructure {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Variables and Data Types
        int age;
        double marks;
        String name;

        // Input
        System.out.print("Enter your name: ");
        name = sc.nextLine();

        System.out.print("Enter your age: ");
        age = sc.nextInt();

        System.out.print("Enter your marks: ");
        marks = sc.nextDouble();

        // Operators
        double total = marks + 10;
        boolean passed = marks >= 40;

        // Output
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Marks: " + marks);
        System.out.println("Marks after bonus: " + total);
        System.out.println("Passed: " + passed);

        sc.close();
    }
}
