package org.example.task5;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class findNumbers {
    List<Integer> values = Arrays.asList(3, 5, 7, 2, 8, 6);

   public int a = values.stream()
            .filter(x -> x > 4)
            .findFirst()
            .get();

    public int b = values.stream()
            .filter(x -> x > 4)
            .findAny()
            .get();



}
