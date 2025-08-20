package ZooClub;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiFunction;

public class ZooClub {
    private Map<Person, List<Pet>> club = new HashMap<>();

    public void addMember(Person person) {
        club.put(person,new ArrayList<>());
    }

    public void addPetToMember(Person person, Pet pet) {
        club.computeIfAbsent(person, k -> new ArrayList<>()).add(pet);
    }

    public void removePetFromPerson(Person person, Pet pet) {
        List<Pet> pets = club.get(person);
        if (pets != null) pets.remove(pet);
    }

    public void removePerson(Person person) {
        club.remove(person);
    }

    public void removePetFromAll(Pet pet){
        for (List<Pet> pets : club.values()) {
            pets.remove(pet);
        }
    }

    public void printlnClub() {
        club.forEach((person, pets) ->
                System.out.println(person + " has pets: " + pets)
        );
    }

}
