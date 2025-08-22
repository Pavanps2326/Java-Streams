package Streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
//Find all employees whose salary > 50,000.
class Employee {
    String name;
    double salary;

    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    public double getSalary() {
        return salary;
    }

    public String getName() {
        return name;
    }

    public String toString() {
        return name + " (" + salary + ")";
    }
}

public class FilterEmployees {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
                new Employee("Alice", 48000),
                new Employee("Bob", 52000),
                new Employee("Charlie", 61000),
                new Employee("Diana", 47000),
                new Employee("Eve", 75000)
        );

        List<Employee> highEarners = employees.stream()
                .filter(emp -> emp.getSalary() > 50000)
                .collect(Collectors.toList());

        System.out.println("Employees with salary > 50,000:");
        highEarners.forEach(System.out::println);
    }
}
