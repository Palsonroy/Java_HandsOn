package org.Streams;

import java.util.Comparator;
import java.util.List;

public class NthSalary {
    public static void main(String[] args) {
        int n=6;
        List<Integer> salaries=List.of(30000, 50000, 70000, 90000, 100000);

        Integer salary= salaries.stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(n - 1)
                .findFirst()
                .orElse(null);
        System.out.println(n+ "th Highest Salary: "+salary);


    }
}
