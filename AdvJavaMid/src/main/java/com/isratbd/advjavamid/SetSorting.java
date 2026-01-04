
package com.isratbd.advjavamid;

import java.util.Set;
import java.util.TreeSet;

public class SetSorting {
    public static void main(String[] args) {
        // TreeSet 
        Set<String> students = new TreeSet<>();

        students.add("Rakib");
        students.add("Anika");
        students.add("Jamal");
        students.add("Borna");
        students.add("Anika"); // duplicate add

        System.out.println("Sorted Students (using Set):");
        for (String s : students) {
            System.out.println(s);
        }
    }
}


