/*
 * Class: CMSC203
 * Instructor: Huseyin Aygun
 * Description: Tests the Lion class using JUnit.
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

public class LionTestStudent {
	
    @Test
    //Checks normal methods
    public void testBasicBehavior() {
        Lion lion = new Lion("Simba", 6, "Panthera leo", "Golden");
        assertEquals("Simba", lion.getName());
        assertEquals(lion, new Lion("Simba", 6, "Panthera leo", "Golden"));
        assertNotEquals(lion, new Lion("Nala", 6, "Panthera leo", "Golden"));
    }
}
