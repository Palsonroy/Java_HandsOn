package org.Streams;

import java.util.Arrays;
import java.util.Comparator;

public class TopThreeHighestSalaries {
    public static void main(String[] args) {

        Employee[] employees = {
                new Employee(1, "john", "DEV", 50000),
                new Employee(2, "parker","HR", 60000),
                new Employee(3,"Mike", "IT", 70000),
                new Employee(4,"Sara", "HR", 80000),
                new Employee(5,"David", "DEV", 90000),
        };

        Arrays.stream(employees)
                .map(Employee::getSalary)
                .distinct()
                .sorted(Comparator.reverseOrder())
                .limit(3)
                .forEach(n-> System.out.println("Top 3 Highest Salaries: "+n));

    }
}
