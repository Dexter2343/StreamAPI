package org.example.task3AndTask4;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {

        List<Person> peoples = List.of(
                new Person("Mike", 32, "Dnipro"),
                new Person("Dmytro", 25, "Kyiv"),
                new Person("Mykola", 36, "Khmelnytskyi"),
                new Person("Eduard", 21, "Vinnytsia"),
                new Person("Oleksiy", 39, "Kyiv"),
                new Person("Olha", 19, "Kyiv"),
                new Person("Panas", 49, "Poltava"),
                new Person("Alex", 30, "London"),
                new Person("Denys", 23, "Dnipro")
        );

        List<String> namesToUpperCase = peoples.stream()
                .map(person -> person.getName().toUpperCase())
                .collect(Collectors.toList());

    List<Person> youngerThan30 = peoples.stream()
                .filter(person -> person.getAge() < 30)
                .toList();
                //youngerThan30.forEach(System.out::println);

        Map<String, List<Person>> peoplesByCity = peoples.stream()
                .collect(Collectors.groupingBy(Person::getCity));

        peoplesByCity.forEach((city, persons) -> {
            //persons.forEach(p -> System.out.println("  " + p));
        });

        List<Person> olderThen25 = peoples.stream()
                .filter(person -> person.getAge() > 25)
                .toList();
        olderThen25.forEach(System.out::println);


    }




}
