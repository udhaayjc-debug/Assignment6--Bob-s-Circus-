/*
 * Class: CMSC203
 * Instructor: Huseyin Aygun
 * Description: Represents a circus lion and its movement, sound, and details.
 * Due: 12/06/2026
 * Platform/compiler: Eclipse / Java
 * 
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any source.
 * I have not given my code to any student.
 * 
 * Name: Udhaay Jayachandran
 */

import java.util.Objects;

public class Lion implements Animal {
    //instance variables
    private String name;
    private int age;
    private String species;
    private String color;

    //constructor
    public Lion(String name, int age, String species, String color) {
        this.name = name;
        this.age = age;
        this.species = species;
        this.color = color;
    }

    // Prints the animal move.
    @Override
    public void move() {
        System.out.println("Jumps.");
    }

    // Prints the animal sound.
    @Override
    public void makeSound() {
        System.out.println("Roar!");
    }

    @Override
    public String getName() { return name; }

    @Override
    public int getAge() { return age; }

    public String getSpecies() { return species; }

    public String getColor() { return color; }

    // Check for null or different class
	// Two lion objects are equal when all their details match.
    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (other == null || getClass() != other.getClass()) return false;
        Lion animal = (Lion) other;
        return age == animal.age && Objects.equals(name, animal.name)
                && Objects.equals(species, animal.species)
                && Objects.equals(color, animal.color);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, age, species, color);
    }

    // Gives the animal details 
    @Override
    public String toString() {
        return "Name: " + name + "\nAge: " + age + "\nSpecies: " + species
                + "\nColor: " + color;
    }
}
