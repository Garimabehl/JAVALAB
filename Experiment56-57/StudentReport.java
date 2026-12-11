
import java.util.*;
import java.util.stream.*;

class Student {
    String name;
    int marks;

    Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    public String toString() {
        return name + " - " + marks;
    }
}

public class StudentReport {
    public static void main(String[] args) {

        List<Student> students = Arrays.asList(
            new Student("Garima", 90),
            new Student("Aman", 60),
            new Student("Rahul", 80),
            new Student("Angel", 45),
            new Student("Uday", 75)
        );

        // 1. Grouping by marks
        Map<Integer, List<Student>> groups =
            students.stream().collect(
                Collectors.groupingBy(s -> s.marks / 10 * 10)
            );

        System.out.println("Grouping:");
        System.out.println(groups);

        // 2. Partitioning students
        Map<Boolean, List<Student>> partition =
            students.stream().collect(
                Collectors.partitioningBy(s -> s.marks >= 50)
            );

        System.out.println("\nPartitioning:");
        System.out.println(partition);

        // 3. Counting students
        long count = students.stream()
            .collect(Collectors.counting());

        System.out.println("\nTotal Students: " + count);

        // 4. Summarizing marks
        IntSummaryStatistics stats = students.stream()
            .collect(Collectors.summarizingInt(s -> s.marks));

        System.out.println("\nMarks Summary:");
        System.out.println("Total: " + stats.getSum());
        System.out.println("Average: " + stats.getAverage());
        System.out.println("Maximum: " + stats.getMax());
        System.out.println("Minimum: " + stats.getMin());
    }
}

