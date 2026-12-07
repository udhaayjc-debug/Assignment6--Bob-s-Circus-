/*
 * Class: CMSC203
 * Instructor: Huseyin Aygun
 * Description: Tests the Circus class using JUnit.
 * Due: 12/06/2026
 * Platform/compiler: Eclipse / Java
 * 
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any source.
 * I have not given my code to any student.
 * 
 * Name: Udhaay Jayachandran
 */
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;


public class CircusTestStudent {
	
    @Test
    // Checks normal methods 
    public void testBasicBehavior() {
        Circus circus = new Circus();
        circus.addAnimal(new Dog("Zoe", 6, "Dog", "Brown"));
        circus.addAnimal(new Bird("Amy", 2, "Bird", "Yellow"));
        circus.addPerson(new Clerk("Sam", 20, 1, "Sales"));
        circus.addBuilding(new Arena("Red", 10, 5));
        assertEquals(2, circus.getAnimals().size());
        assertEquals(1, circus.getPersons().size());
        assertEquals(1, circus.getBuildings().size());
        circus.sortAnimalsByAge();
        assertEquals("Amy", circus.getAnimals().get(0).getName());
        circus.sortAnimalsByName();
        assertEquals("Amy", circus.getAnimals().get(0).getName());
        assertNotNull(circus.searchAnimalByName("zoe"));
        assertNull(circus.searchAnimalByName("Missing"));
    }
}
