package org.Streams;

import java.util.Comparator;
import java.util.List;

/* Time complexity: O(n log n). */

public class SecondHighestSalary {
    public static void main(String[] args) {
        List<Integer> salaries=List.of(30000, 50000, 70000, 90000, 100000);
       Integer secondHighestSalary= salaries.stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst()
                .orElse(null);
        System.out.println("Second Highest Salary: "+secondHighestSalary);

        salaries.stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .limit(3)
                .forEach(n-> System.out.println("Top 3 salaries: "+n));
    }

}
