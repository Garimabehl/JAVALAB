
import java.util.ArrayList;

public class ArrayListDemo {
    public static void main(String[] args) {

        ArrayList<String> names = new ArrayList<>();

        // Add elements
        names.add("Garima");
        names.add("Aman");
        names.add("Rahul");

        System.out.println("ArrayList: " + names);

        // Remove element
        names.remove("Aman");
        System.out.println("After removing: " + names);

        // Search element
        if (names.contains("Garima")) {
            System.out.println("Garima found");
        } else {
            System.out.println("Garima not found");
        }
    }
}
