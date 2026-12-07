/*
 * Class: CMSC203
 * Instructor: Huseyin Aygun
 * Description: Tests the Horse class using JUnit.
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

public class HorseTestStudent {
    
	@Test
	//Checks normal methods
    public void testBasicBehavior() {
        Horse horse = new Horse("Spirit", 4, "Mustang", "Brown");
        assertEquals(4, horse.getAge());
        assertTrue(horse.toString().contains("Mustang"));
        assertNotEquals(horse, new Horse("Spirit", 5, "Mustang", "Brown"));
    }
}
