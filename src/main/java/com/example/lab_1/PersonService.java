package com.example.lab_1;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PersonService {
    private List<Person> people;

    @PostConstruct
    public void init() {
        people = new ArrayList<>();
        people.add(new Person("Jan", "Kowalski"));
        people.add(new Person("Anna", "Nowak"));
    }

    public List<Person> getPeople() {
        return people;
    }

    public Person getPerson(int index) {
        if (index < 0 || index >= people.size()) {
            return null;
        }
        return people.get(index);
    }

    public void addPerson(Person person) {
        people.add(person);
    }

    public Person setPerson(int index, Person person) {
        if (index < 0 || index >= people.size()) {
            return null;
        }
        people.set(index, person);
        return person;
    }

    public boolean removePerson(int index) {
        if (index < 0 || index >= people.size()) {
            return false;
        }
        people.remove(index);
        return true;
    }
}