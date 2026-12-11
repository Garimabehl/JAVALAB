
import java.util.HashSet;

public class HashSetDemo {
    public static void main(String[] args) {

        HashSet<String> set = new HashSet<>();

        set.add("Apple");
        set.add("Mango");
        set.add("Banana");
        set.add("Apple"); // Duplicate ignored

        System.out.println("HashSet: " + set);

        set.remove("Mango");
        System.out.println("After removal: " + set);

        System.out.println("Apple found: " + set.contains("Apple"));
    }
}

