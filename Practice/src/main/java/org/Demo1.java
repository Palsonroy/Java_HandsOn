package org;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Demo1 {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>();
        names.add("john");
        names.add("peter");
        names.add("james");
        names.add("john");
        System.out.println(names);
        System.out.println(names.get(1));
        names.set(2, "jason");
        System.out.println(names);


        Set<String> cities = new HashSet<>();
        cities.add("pune");
        cities.add("mumbai");
        cities.add("bangalore");
        cities.add("pune");
        System.out.println(cities);
    }
}
