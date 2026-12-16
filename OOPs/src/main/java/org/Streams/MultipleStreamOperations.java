package org.Streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class MultipleStreamOperations {
    public static void main(String[] args) {

        Employee[] employees = {
                new Employee(1,"John", "HR",50000),
                new Employee(2,"Jane", "DEV",60000),
                new Employee(3,"Bob", "IT",70000),
                new Employee(4,"Alice", "TEST", 80000)
        };
        System.out.println("******** Above average salary employees *********");

        double average = Arrays.stream(employees)
                .mapToDouble(Employee::getSalary)
                .average()
                .orElse(0);
        Arrays.stream(employees)
                .filter(n->n.getSalary()>average)
                .forEach(n-> System.out.println(n.getName()+" : "+n.getSalary()));

        System.out.println("******** Sorting employees by salary *******");
        Arrays.stream(employees)
                .sorted(Comparator.comparingDouble(Employee::getSalary))
                .forEach(n-> System.out.println(n.getName()+" : "+n.getSalary()));

        System.out.println("******** Sorting employees by salary descending *******");
        Arrays.stream(employees)
                .sorted(Comparator.comparingDouble(Employee::getSalary)
                        .reversed())
                .forEach(n-> System.out.println(n.getName()+" : "+n.getSalary()));

        System.out.println("******* Second Highest salary *******");
        Double secondHighestSalary = Arrays.stream(employees)
                .map(Employee::getSalary)
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst()
                .orElse(null);
        System.out.println(secondHighestSalary);
        System.out.println("******* 3rd Highest salary *******");

        Arrays.stream(employees)
                .map(Employee::getSalary)
                .distinct()
                .sorted(Comparator.reverseOrder())
                .limit(3)
                .forEach(n-> System.out.println(n));

        System.out.println("******* Highest salary in each department *******");
        Map<String, Employee> collect = Arrays.stream(employees)
                .collect(Collectors.groupingBy(Employee::getDepartment,
                        Collectors.collectingAndThen(
                                Collectors.maxBy(
                                        Comparator.comparingDouble(
                                                Employee::getSalary)), Optional::get)));


        collect.forEach((department, employe)->{
            System.out.println("Department: "+department+", Employee: "+employe.getName()+", Salary: "+employe.getSalary());
        });

    }
}
