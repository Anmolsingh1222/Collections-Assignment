package collection.advancemapping1;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class EmployeesAboveAverageSalary {

    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
                new Employee("Anmol", "IT", 50000),
                new Employee("Rahul", "HR", 70000),
                new Employee("Amit", "Finance", 90000),
                new Employee("Priya", "IT", 40000)
        );

        // Calculate average salary
        double averageSalary = employees.stream()
                .mapToDouble(Employee::getSalary)
                .average()
                .orElse(0);

        // Extract names of employees earning more than average salary
        List<String> employeeNames = employees.stream()
                .filter(employee -> employee.getSalary() > averageSalary)
                .map(Employee::getName)
                .collect(Collectors.toList());

        System.out.println("Average Salary: " + averageSalary);
        System.out.println("Employees earning more than average salary: " + employeeNames);
    }
}