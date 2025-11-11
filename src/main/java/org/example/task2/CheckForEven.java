package org.example.task2;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class CheckForEven {
    List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6,
            7, 8, 9, 10);

    //int addAll = 0;



    Predicate<Integer> isEven = n -> n % 2 == 0;

    public void squareStream() {
      int sum = numbers.stream()
               .filter(isEven)
               .map(n -> n *n)
               .peek(System.out::println)
               .reduce(0, Integer::sum);

        System.out.println("Sum  " + sum);
    }


    public void SquareLoop() {
        int sum = 0;
        for (int n : numbers) {
            if (isEven.test(n)) {
                int square = n * n;
                System.out.println(square);
                sum += square;
            }
        }
        System.out.println("Sum " + sum);
    }

}