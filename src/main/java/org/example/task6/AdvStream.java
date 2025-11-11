package org.example.task6;

import java.util.AbstractMap;
import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class AdvStream {
    List<String> courses = List.of("Java",
            "Python", "C++", "JavaScript", "Kotlin");

    String startWithJ = courses.stream()
            .filter(s -> s.startsWith("J"))
            .collect(Collectors.joining(", "));

    String countCharacters = String.valueOf(courses.stream()
            .filter(s -> s.startsWith("J"))
            .mapToInt(String::length)
            .sum());

    public static void main(String[] args) {
        AdvStream advStream = new AdvStream();
        System.out.println(advStream.startWithJ);
        System.out.println(advStream.countCharacters);
    }



}
