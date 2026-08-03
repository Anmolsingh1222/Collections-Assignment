package collection.advancemapping1;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class UniqueDepartments {

    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
                new Employee("Anmol", "IT", 50000),
                new Employee("Rahul", "HR", 60000),
                new Employee("Priya", "IT", 70000),
                new Employee("Amit", "Finance", 80000),
                new Employee("Neha", "HR", 65000)
        );

        List<String> departments = employees.stream()
                .map(Employee::getDepartment)
                .distinct()
                .collect(Collectors.toList());

        System.out.println("Unique Departments: " + departments);
    }
}