package FunctionalInterfaceAssignment;

import java.util.*;

class Employee1 {
    private String name;
    private String gender;
    private int experience;
    public Employee1(String name, String gender, int experience) {
        this.name = name;
        this.gender = gender;
        this.experience = experience;
    }
    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Employee{name='" + name + "', gender='" + gender + "', experience=" + experience + "}";
    }
}

public class Main {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
                new Employee("Alice", "Female", 8),
                new Employee("Bob", "Male", 10),
                new Employee("Andrew", "Male", 3),
                new Employee("Catherine", "Female", 4),
                new Employee("Anita", "Female", 6)
        );

        List<Employee> filtered = employees.stream()
                .filter(emp -> emp.getName().startsWith("A"))
                .toList();

        filtered.forEach(System.out::println);
    }
}

