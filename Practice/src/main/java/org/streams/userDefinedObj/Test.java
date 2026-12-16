package org.streams.userDefinedObj;
import org.w3c.dom.ls.LSOutput;

import java.util.*;
import java.util.stream.Collectors;

public class Test {
    public static void main(String[] args) {
        List<Employee> emp= Arrays.asList(
                new Employee("Palson",50000,1228455,"Warangal","HR"),
                new Employee("Ravi",50500,1228055,"vijayawada","HR"),
                new Employee("akhil",65000,1228244,"Hyd","financial department"),
                new Employee("hemanth",65000,1228208,"Vizag","financial department"),
                new Employee("akhilvinay",70000,1228044,"kakinada","news-media department")
        );
        System.out.println("******* Emp from specific city and Count **************");
         emp.stream().filter(x -> x.getCity().equals("Hyd"))
                 .forEach(System.out::println);

         //To get the count
        long hyd = emp.stream().filter(x -> x.getCity().equals("Hyd"))
                .count();
        System.out.println(hyd );

        System.out.println();
        System.out.println("**************SALARY GREATER THAN 50000************");
        //SALARY GREATER THAN 50000
        emp.stream().filter(x-> x.getSalary()>50000)
                .forEach(System.out::println);

        System.out.println();
        System.out.println("******* IN UPPERCASE AND IN ALPHABETICAL ORDER");
         emp.stream().map(x-> x.getEmpName().toUpperCase())
                 .sorted()
                 .forEach(System.out::println);

        System.out.println();
        System.out.println("****** GET THE EMP WHERE DEPT IS FINANCIAL & IF NOT THROW EXCEPTION");
        Optional<Employee> financialDepartment = emp.stream().filter(x -> x.getDepartment().equals("financial department"))
                .findFirst();
        financialDepartment.ifPresent(System.out::println);
        //for not present.
        emp.stream().filter(x -> x.getDepartment().equals("HR"))
                .findFirst()
                .orElseThrow(()-> new EmpNotFound("emp not present"));

        System.out.println();
        System.out.println("******* GET ALL EMP IN SPECIFIC DEPARTMENT");
        emp.stream().filter(x-> x.getDepartment().equals("HR"))
                .forEach(System.out::println);

        System.out.println();
        System.out.println("******* TOTAL SALARY FROM SPECIFIC DEPT");
        double hr = emp.stream()
                .filter(x -> x.getDepartment().equals("HR"))
                .mapToDouble(Employee::getSalary).sum();
        System.out.println(hr);

        Double hr1 = emp.stream().filter(n -> n.getDepartment().equals("financial department"))
                .collect(Collectors.summingDouble(Employee::getSalary));
        System.out.println(hr1);

        System.out.println("******* ALL EMP SALARY GREATER THAN A SPECIFIC VALUE ***********");
        boolean b = emp.stream()
                .allMatch(x -> x.getSalary() >= 50000);
        System.out.println(b);

        System.out.println("******** ATLEAST ONE EMP MATCHES ***********");
        boolean b1 = emp.stream()
                .anyMatch(n -> n.getSalary() > 50500);
        System.out.println(b1);

        System.out.println("****** SUM ALL EMP AND AVG *******");

        double sum = emp.stream()
                .mapToDouble(Employee::getSalary).sum();
        System.out.println(sum);

        Double collect = emp.stream().collect(Collectors.summingDouble(Employee::getSalary));
        System.out.println(collect);

        double asDouble = emp.stream()
                .mapToDouble(Employee::getSalary).average().getAsDouble();
        System.out.println("avg: " + asDouble);
        Double collect1 = emp.stream().collect(Collectors.averagingDouble(Employee::getSalary));
        System.out.println("avg: " + collect1);

        System.out.println();
        System.out.println("******* MAP OF EMP NAMES ************");
        Map<String, Double> collect2 = emp.stream()
                .collect(Collectors.toMap(Employee::getEmpName, Employee::getSalary));
        collect2.forEach((name,sal)->{
            System.out.println(name +"\t"+sal);
        });

        System.out.println("***** salary from highiest to lowest *******");
        emp.stream()
                .sorted((x,y)->((Double) y.getSalary()).compareTo(x.getSalary()))
                .forEach(System.out::println);

        System.out.println(" ******** ALTERNATIVE WAY *******");
        emp.stream()
                .sorted(Comparator.comparing(Employee::getSalary).reversed()).forEach(System.out::println);

        System.out.println();
        System.out.println("******** get the emp with highest salary *********");
        Employee employee = emp.stream().
                sorted(Comparator.comparing(Employee::getSalary).reversed()).findFirst().get();
        System.out.println(employee);

        Optional<Employee> max = emp.stream()
                .max(Comparator.comparing(Employee::getSalary));

        max.ifPresent(System.out::println);

        System.out.println();
        System.out.println("******** get the emp with second highest salary if both emps having same salary *********");
//        Employee secHigh = emp.stream().
//                sorted(Comparator.comparing(Employee::getSalary).reversed())
//                .skip(1)
//                .findFirst()
//                .get();
        Double v = emp.stream()
                .map(Employee::getSalary)
                .sorted((sal1, sal2) -> sal2.compareTo(sal1))
                .skip(1)
                .findFirst()
                .get();
        emp.stream().filter(empl->empl.getSalary()== v).forEach(System.out::println);

        System.out.println();
        System.out.println("******* Emp having more than above average salary ********");
        double avg = emp.stream()
                .mapToDouble(Employee::getSalary)
                .average()
                .getAsDouble();
        System.out.println("avg: "+ avg);

        Double collect3 = emp.stream()
                .collect(Collectors.averagingDouble(Employee::getSalary));
        System.out.println("average:" + collect3);
        emp.stream()
                .filter(x->x.getSalary()>avg).forEach(System.out::println);

        System.out.println();
        System.out.println("***** GET THE EMP WITH LONGEST NAME ******");
        Optional<Employee> max1 = emp.stream()
                .max(Comparator.comparing(Employee::getEmpName));
        max1.ifPresent(System.out::println);

                //ADVANCE TOPICS

        System.out.println();
        System.out.println("**** LIST ALL THE EMP BY DEPARTMENT *****");
        Map<String, List<Employee>> collect4 = emp.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment));
        collect4.forEach((dept, employe)-> System.out.println("depart: "+ dept + " employee : "+ employe));

        System.out.println();
        System.out.println("********* COUNT OF EMP BASED ON EACH DEPT");
      emp.stream()
              .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting()))
              .forEach((dept, emps)->{
                  System.out.println(dept +"\t"+ emps);
              });


        System.out.println();
        System.out.println("********* SUM OF SALARIES OF ALL THE EMP BY DEPT");
        emp.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,Collectors.summingDouble(Employee::getSalary)))
                .forEach((dept,salary)-> System.out.println(dept+"\t"+salary));


        System.out.println();
        System.out.println("********* AVG OF SALARIES OF ALL THE EMP PER DEPT");
        emp.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,Collectors.averagingDouble(Employee::getSalary)))
                .forEach((dept,sal)-> System.out.println(dept+"\t"+sal));

        System.out.println();
        System.out.println("******* CHECK EMP BELONGS TO SPECIFIC DEPART*********");
        boolean hr2 = emp.stream()
                .anyMatch(e -> e.getDepartment().equals("HR"));
        System.out.println(hr2);


        System.out.println();
        System.out.println("******* LIST ALL THE EMP GROUPING BY CITIES BUT BELONGS TO SAME DEPART  *********");
        Map<String, List<Employee>> collect5 = emp.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment));
        collect5.forEach((dept,empList)->{
            System.out.println("Department "+ dept);
            empList.stream()
                    .collect(Collectors.groupingBy(Employee::getCity))
                    .forEach((city,emps)->{
                        System.out.println("emp in city : " +city);
                        emps.forEach(empls-> System.out.println(empls.getEmpName()));
                    });
        });

    }
}