/*
 * Class: CMSC203
 * Instructor: Huseyin Aygun
 * Description: Stores and manages circus animals, people, and buildings, including sorting and searching.
 * Due: 12/06/2026
 * Platform/compiler: Eclipse / Java
 * 
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any source.
 * I have not given my code to any student.
 * 
 * Name: Udhaay Jayachandran
 */

import java.util.ArrayList;
import java.util.List;

public class Circus {
	
	private List<Animal> animals;
	private List<Person> persons;
	private List<Building> buildings;

	public Circus() {
		animals = new ArrayList<>();
		persons = new ArrayList<>();
		buildings = new ArrayList<>();
	}

	// Add building
    // Student Code
	public void addBuilding(Building building) {
		buildings.add(building);
	}

	// Display building
    // Student Code
	public void displayAllBuildings() {
		for (Building building : buildings) {
			System.out.println(building);
			System.out.println();
		}
	}

 	// Add person
    // Student Code
	public void addPerson(Person person) {
		persons.add(person);
	}

	// Display person
	public void displayAllPersons() {
		for (Person person : persons) {
			System.out.println(person);
			System.out.println();
		}
	}

	// Add animal
	public void addAnimal(Animal animal) {
		animals.add(animal);
	}

	// Prints each animal's information /
	public void displayAllAnimals() {
		for (Animal animal : animals) {
			System.out.println(animal);
			animal.makeSound();
			animal.move();
			System.out.println();
		}
	}

	// Selection sort: find the youngest animal and swap it.
	public void sortAnimalsByAge() {
		for (int i = 0; i < animals.size() - 1; i++) {
			int lowestIndex = i;
			for (int j = i + 1; j < animals.size(); j++) {
				if (animals.get(j).getAge() < animals.get(lowestIndex).getAge()) {
					lowestIndex = j;
				}
			}
			Animal temp = animals.get(i);
			animals.set(i, animals.get(lowestIndex));
			animals.set(lowestIndex, temp);
		}
	}

	// Selection sort: arrange the animal names alphabetically.
	public void sortAnimalsByName() {
		for (int i = 0; i < animals.size() - 1; i++) {
			int firstIndex = i;
			for (int j = i + 1; j < animals.size(); j++) {
				if (animals.get(j).getName().compareToIgnoreCase(animals.get(firstIndex).getName()) < 0) {
					firstIndex = j;
				}
			}
			Animal temp = animals.get(i);
			animals.set(i, animals.get(firstIndex));
			animals.set(firstIndex, temp);
		}
	}

	// Search for an animal by name
	public Animal searchAnimalByName(String name) {
		for (Animal animal : animals) {
			if (animal.getName().equalsIgnoreCase(name)) {
				System.out.println("Animal found:");
				System.out.println(animal);
				return animal;
			}
		}
		System.out.println("Animal not found.");
		return null;
	}

	public List<Animal> getAnimals() {
		return animals;
	}

	public List<Person> getPersons() {
		return persons;
	}

	public List<Building> getBuildings() {
		return buildings;
	}
}
