
import java.util.*;
import java.io.*;

// Student class
class Student {
    int id;
    String name;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public String toString() {
        return id + "," + name;
    }
}

// Generic class
class StudentManager<T> {
    ArrayList<T> list = new ArrayList<>();

    void add(T data) {
        list.add(data);
    }

    void display() {
        for (T data : list) {
            System.out.println(data);
        }
    }
}

public class StudentFile {
    public static void main(String[] args) {

        StudentManager<Student> manager = new StudentManager<>();

        // Add records
        manager.add(new Student(101, "Garima"));
        manager.add(new Student(102, "Aman"));

        // WRITE into file
        try {
            FileWriter fw = new FileWriter("student.txt");

            for (Student s : manager.list) {
                fw.write(s.toString() + "\n");
            }

            fw.close();
            System.out.println("Data Written Successfully!");

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

        // READ from file
        ArrayList<String> records = new ArrayList<>();

        try {
            BufferedReader br = new BufferedReader(
                new FileReader("student.txt")
            );

            String line;

            while ((line = br.readLine()) != null) {
                records.add(line);
            }

            br.close();

            System.out.println("\nStudent Records:");
            for (String record : records) {
                System.out.println(record);
            }

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

        // SEARCH record
        System.out.println("\nSearching Student ID 101:");

        for (String record : records) {
            if (record.startsWith("101,")) {
                System.out.println("Found: " + record);
            }
        }

        // UPDATE record
        for (int i = 0; i < records.size(); i++) {
            if (records.get(i).startsWith("101,")) {
                records.set(i, "101,Garima Behl");
            }
        }

        // Write updated records into file
        try {
            FileWriter fw = new FileWriter("student.txt");

            for (String record : records) {
                fw.write(record + "\n");
            }

            fw.close();
            System.out.println("\nRecord Updated Successfully!");

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

        // Display updated records
        System.out.println("\nUpdated Student Records:");
        for (String record : records) {
            System.out.println(record);
        }
    }
}

