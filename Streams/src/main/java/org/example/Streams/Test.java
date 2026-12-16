package Streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Test {
    public static void main(String[] args) {
        List<Student> students = Arrays.asList(
                new Student("palson", "roy", "nspt", 7,28,"mech"),
                new Student("rahul", "raj", "kk", 8,29,"civil"),
                new Student("naveen", "m", "hyd", 9,30,"eee")
        );

        students.stream()
                .filter(n->n.getGrade()>7.0)
                .forEach(s-> System.out.println(s.getFirstName()+" "+s.getLastName()+" "+s.getGrade()));

        //highest grade student
        Student student = students.stream()
                .reduce((s1, s2) -> s1.getGrade() > s2.getGrade() ? s1 : s2).get();
        System.out.println(student.getFirstName() + " " + student.getLastName() + " " + student.getGrade());


        //count num of students in each department
        Map<String, Long> collect = students.stream()
                .collect(Collectors.groupingBy(Student::getDepartment, Collectors.counting()));
        System.out.println(collect);

        //avg grade per department
        students.stream()
                .collect(Collectors.groupingBy(Student::getDepartment,Collectors.averagingDouble(Student::getGrade)))
                .forEach((department, avgGrade) -> System.out.println(department + ": " + avgGrade));

        //sorted by age and then by grade
       students.stream().sorted(Comparator.comparingInt(Student::getAge)
                .thenComparingDouble(Student::getGrade)).forEach(System.out::println);

//longest full name
        String s1 = students.stream()
                .map(s -> s.getFirstName() + " " + s.getLastName())
                .max(Comparator.comparingInt(String::length)).get();
        System.out.println(s1);


    }

}
