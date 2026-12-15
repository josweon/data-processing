package com.pluralsight.streams;

import com.pluralsight.Person;

import java.util.ArrayList;
import java.util.List;

public class Program {
    static ArrayList<Person> group = new ArrayList<>();

    public static void main(String[] args) {
        loadGroup();
        if (searchName("jaxen").isEmpty()) {
            System.out.println("Didn't process");
        } else
            System.out.println("success");

        searchName("jaxen").forEach(System.out::println);
    }

    public static List<Person> searchName(String name) {
        return group.stream().filter(p -> p.getName().toLowerCase().contains(name)).toList();
    };

    static public void loadGroup() {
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
