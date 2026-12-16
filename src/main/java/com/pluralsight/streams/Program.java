package com.pluralsight.streams;

import com.pluralsight.Person;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Program {
    static ArrayList<Person> group = new ArrayList<>();

    public static void main(String[] args) {
        loadGroup();
//        System.out.println(getAverageAge());
//        if (searchName("jaxen").isEmpty()) {
//            System.out.println("Didn't process");
//        } else
//            System.out.println("success");
//
//        searchName("jaxen").forEach(System.out::println);

//      @todo:USE sorted() Display the age of the oldest person in the list.
        int oldestPerson = group.stream().map(Person::getAge).sorted(Comparator.reverseOrder()).findFirst().orElse(0);
        System.out.println(oldestPerson);

//      @todo:USE map() and reduce() Display the age of the youngest person in the list.
        int youngestPerson = group.stream().map(Person::getAge).reduce(Integer::min).orElse(0);
        System.out.println(youngestPerson);
    }

    public static List<Person> searchName(String name) {
        return group.stream().filter(p -> p.getName().toLowerCase().contains(name)).toList();
    }

//    Replace the for loop in your average age calculation with stream methods.
//    HINT: You will need to chain multiple methods together: i.e. map(), reduce()

    public static double getAverageAge() {
        // could use, double total = group.steam().map(Person::getAge).reduce(0, (total, qty) -> total + qty));
        // then calculate the average: total / group.size()
        return group.stream().mapToDouble(Person::getAge).average().orElse(0.0);
    }

    public static void loadGroup() {
        group.add(new Person("Vincent", "Snyder", 20));
        group.add(new Person("Jaxen", "Saunders", 21));
        group.add(new Person("Johnathan", "Proctor", 22));
        group.add(new Person("Remy", "Williams", 23));
        group.add(new Person("Elvia", "Williams", 24));
        group.add(new Person("Jayceon", "Berger", 24));
        group.add(new Person("Aurelia", "Bullock", 25));
        group.add(new Person("Lucia", "Hill", 26));
        group.add(new Person("Baker", "Garrett", 27));
        group.add(new Person("Maryellan", "Todd", 28));
    }
}
