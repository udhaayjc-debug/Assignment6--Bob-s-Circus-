/*
 * Class: CMSC203
 * Instructor: Huseyin Aygun
 * Description: Tests the Dog class using JUnit.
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

public class DogTestStudent {
   
	@Test
	// Checks normal methods
    public void testBasicBehavior() {
        Dog dog = new Dog("Rocky", 5, "Labrador", "Brown");
        assertEquals("Rocky", dog.getName());
        assertEquals(5, dog.getAge());
        assertEquals(dog, dog.clone());
        assertNotSame(dog, dog.clone());
        assertNotEquals(dog, new Dog("Rocky", 6, "Labrador", "Brown"));
    }
}
