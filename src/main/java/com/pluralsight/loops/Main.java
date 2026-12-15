package com.pluralsight.loops;

import com.pluralsight.Person;

import java.sql.SQLOutput;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Person> people = new ArrayList<>();

        Person person1 = new Person("Vincent", "Snyder", 20);
        people.add(person1);
        Person person2 = new Person("Jaxen", "Saunders", 21);
        people.add(person2);
        Person person3 = new Person("Johnathan", "Proctor", 22);
        people.add(person3);
        Person person4 = new Person("Remy", "Williams", 23);
        people.add(person4);
        Person person5 = new Person("Elvia", "Williams", 24);
        people.add(person5);
        Person person6 = new Person("Jayceon", "Berger", 24);
        people.add(person6);
        Person person7 = new Person("Aurelia", "Bullock", 25);
        people.add(person7);
        Person person8 = new Person("Lucia", "Hill", 26);
        people.add(person8);
        Person person9 = new Person("Baker", "Garrett", 27);
        people.add(person9);
        Person person10 = new Person("Maryellan", "Todd", 28);
        people.add(person10);

        for (Person p : people) {
            System.out.println(p.getName());
        }
    }
}
