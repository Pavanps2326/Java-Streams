package Streams;
import java.util.*;
import java.util.stream.Collectors;

class Employe {
    String name;
    String department;
    double salary;

    public Employe(String name, String department, double salary) {
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public String getDepartment() {
        return department;
    }

    public String toString() {
        return name + " (" + salary + ")";
    }
}

public class GroupByDepartment {
    public static void main(String[] args) {
        List<Employe> employees = Arrays.asList(
                new Employe("Alice", "HR", 50000),
                new Employe("Bob", "Engineering", 75000),
                new Employe("Charlie", "HR", 52000),
                new Employe("Diana", "Engineering", 80000),
                new Employe("Eve", "Sales", 60000)
        );

        Map<String, List<Employe>> employeesByDept = employees.stream()
                .collect(Collectors.groupingBy(Employe::getDepartment));

        // Print grouped employees
        employeesByDept.forEach((dept, empList) -> {
            System.out.println(dept + ":");
            empList.forEach(e -> System.out.println("  " + e));
        });
    }
}
