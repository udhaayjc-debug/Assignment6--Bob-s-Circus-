/*
 * Class: CMSC203
 * Instructor: Huseyin Aygun
 * Description: Tests the Clerk class using JUnit.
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

public class ClerkTestStudent {
	
    @Test
    //Checks normal methods
    public void testBasicBehavior() {
        Clerk clerk = new Clerk("Udhaay", 35, 10, "Manager");
        assertEquals("Udhaay", clerk.getName());
        assertEquals(35, clerk.getAge());
        assertEquals(10, clerk.getYearsWorked());
        assertEquals("Manager", clerk.getJob());
        assertTrue(clerk.toString().contains("Job: Manager"));
    }
}
