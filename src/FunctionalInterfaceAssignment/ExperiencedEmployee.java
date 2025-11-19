package FunctionalInterfaceAssignment;
import java.util.*;

class Employee {
    private String name;
    private String gender;
    private int experience;

    public Employee(String name, String gender, int experience) {
        this.name = name;
        this.gender = gender;
        this.experience = experience;
    }

    public String getName() {
        return name;
    }

    public String getGender() {
        return gender;
    }

    public int getExperience() {
        return experience;
    }

    @Override
    public String toString() {
        return "Employee{name='" + name + "', gender='" + gender + "', experience=" + experience + "}";
    }
}
public class ExperiencedEmployee {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
                new Employee("Alice", "Female", 8),
                new Employee("Bob", "Male", 10),
                new Employee("Catherine", "Female", 4),
                new Employee("Diana", "Female", 6),
                new Employee("Ethan", "Male", 3)
        );
        List<Employee> filtered = employees.stream()
                .filter(emp -> emp.getGender().equalsIgnoreCase("Female") && emp.getExperience() > 5)
                .toList();

        filtered.forEach(System.out::println);
    }
}
