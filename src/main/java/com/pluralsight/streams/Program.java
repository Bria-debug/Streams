package com.pluralsight.streams;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        List<Person> people = new ArrayList<>();
        people.add(new Person("Leeann","Smith", 30));
        people.add(new Person("Lilac","Laundry",22));
        people.add(new Person("Lisa","Linton",44));
        people.add(new Person("Liandra","LeBon",70));
        people.add(new Person("Lebron","Lipton",50));
        people.add(new Person("Laura","Leaf",33));
        people.add(new Person("Laney","Loo",66));
        people.add(new Person("Lucy","Lane",25));
        people.add(new Person("Lucki","Linderton",60));
        people.add(new Person("Luna","Lushious",32));

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a first or last name to search:");
        String search = scanner.nextLine().toLowerCase();

        List<Person> matches = new ArrayList<>();

        for(Person p: people){
            if(p.getFirstName().toLowerCase().contains(search) ||
            p.getLastName().toLowerCase().contains(search)){
                matches.add(p);
            }
        }
        System.out.println("\nPeople with matching names:");
        for (Person person: matches){
            System.out.println(person.getFirstName()+""+ person.getLastName());
        }
    }
    }

