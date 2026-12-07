
/*
 * Class: CMSC203
 * Instructor: Huseyin Aygun
 * Description: Tests the Bird class using JUnit.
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

public class BirdTestStudent {

	@Test
	// Checks normal methods.
	public void testBasicBehavior() {

		Bird bird = new Bird("Tweety", 2, "Canary", "Yellow");
		assertEquals("Tweety", bird.getName());
		assertEquals(2, bird.getAge());
		assertEquals(bird, new Bird("Tweety", 2, "Canary", "Yellow"));
		assertNotEquals(bird, new Bird("Polly", 2, "Canary", "Yellow"));

	}
}
