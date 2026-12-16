package org.Streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class AllSortingOps {
    public static void main(String[] args) {
        Employee[] employees = {
                new Employee(1,"John", "HR",50000),
                new Employee(2,"Jane", "DEV",60000),
                new Employee(3,"Bob", "IT",70000),
                new Employee(4,"Alice", "TEST", 80000)
        };
        System.out.println("***** Ascending order ***********");
        //Ascending order
        List<Employee> list = Arrays.stream(employees)
                .sorted(Comparator.comparingDouble(Employee::getSalary))
                .toList();
        System.out.println("Ascending order of salary: ");
        list.forEach(e-> System.out.println(e.getName()+" "+e.getSalary()));

        System.out.println("***** Descending order ***********");
        //Descending order
        List<Employee> list1=Arrays.stream(employees)
                .sorted(Comparator.comparingDouble(Employee::getSalary).reversed()).toList();

        list1.forEach(e-> System.out.println(e.getName()+" "+e.getSalary()));

        System.out.println("***** Sort by salary, then name **********");
        //Sort by salary, then name
      List<Employee>list2=  Arrays.stream(employees)
              .sorted(Comparator.comparingDouble(Employee::getSalary)
                      .thenComparing(Employee::getName)).toList();
      list2.forEach(e-> System.out.println(e.getName()+" "+e.getSalary() + " "+ e.getDepartment()));
    }
}
