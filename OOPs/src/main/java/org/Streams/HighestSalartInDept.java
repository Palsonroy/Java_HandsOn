package org.Streams;

import java.util.*;
import java.util.stream.Collectors;

// highest salary in each department

public class HighestSalartInDept {
    public static void main(String[] args) {

        Employee[] employees = {
                new Employee(1, "john", "DEV", 50000),
                new Employee(2, "parker","HR", 60000),
                new Employee(3,"Mike", "IT", 70000),
                new Employee(4,"Sara", "HR", 80000)
        };

        Map<String, Optional<Employee>> collect = Arrays.stream(employees)
                .collect(Collectors.groupingBy(Employee::getDepartment,
                        Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary))));

                if(!collect.isEmpty()){
                    collect.forEach((department, employee) -> {
                        System.out.println("Department: " + department + ", Employee: " + employee.get().getName() + ", Salary: " + employee.get().getSalary());
                    });
    }

              List<Employee> salary  =Arrays.stream(employees)
                        .filter(e->e.getSalary()> 50000)
                        .toList();
                salary.forEach(employee -> System.out.println(employee.getName()));


    }
}
