package org.example.task1;

import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class FunctionalDemo{
    public static void main(String[] args) {
        Predicate<String> startWithUppercase = str -> Character.isUpperCase(str.charAt(0));
        System.out.println(startWithUppercase.test("Hello"));
        System.out.println(startWithUppercase.test("hello"));

        Supplier<Double> randomDouble = () -> Math.random();
        System.out.println(randomDouble.get());

        Function<String, Integer> returnLength = str -> str.length();
        System.out.println(returnLength.apply("Hello"));

    }
}
