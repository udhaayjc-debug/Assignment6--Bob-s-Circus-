
/*
 * Class: CMSC203
 * Instructor: Huseyin Aygun
 * Description: Tests the Acrobatic class using JUnit.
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


public class AcrobaticTestStudent {
	
	@Test
	// Checks normal methods.
	public void testBasicBehavior() {

		Acrobatic acrobat = new Acrobatic("Udhaay", 21, 1, "Trapeze");
		assertEquals("Udhaay", acrobat.getName());
		assertEquals(21, acrobat.getAge());
		assertEquals(1, acrobat.getYearsWorked());
		assertEquals("Trapeze", acrobat.getJob());
		assertTrue(acrobat.toString().contains("Job: Trapeze"));

	}
}