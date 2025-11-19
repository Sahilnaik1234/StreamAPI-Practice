package FunctionalInterfaceAssignment;
import java.util.*;
import java.util.stream.*;

class Student {
    String name;
    int grade;

    Student(String name, int grade) {
        this.name = name;
        this.grade = grade;
    }

    @Override
    public String toString() {
        return name + " (" + grade + ")";
    }
}
public class StreamFilter {
    public static void main(String[] args) {
        List<Student> students = Arrays.asList(
                new Student("Alice", 85),
                new Student("Bob", 45),
                new Student("Charlie", 65),
                new Student("David", 30)
        );

        students.stream()
                .filter(s -> s.grade >= 50)
                .forEach(System.out::println);
    }
}
