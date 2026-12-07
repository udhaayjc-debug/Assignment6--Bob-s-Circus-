
/*
 * Class: CMSC203
 * Instructor: Huseyin Aygun
 * Description: Tests the Arena class using JUnit.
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

/** Checks normal methods and a few alternate values. */
public class ArenaTestStudent {
	
	
	@Test
	// Checks normal methods.
	public void testBasicBehavior() {
		
		Arena arena = new Arena("Blue", 100, 50);
		assertEquals("Arena", arena.getBuildingType());
		arena.setSize(80, 40);
		arena.setColor("Red");
		arena.setBuildingType("Large Arena");
		assertEquals(80.0, arena.getLength(), 0.001);
		assertEquals(40.0, arena.getWidth(), 0.001);
		assertEquals("Red", arena.getColor());
		assertTrue(arena.toString().contains("Large Arena"));
		
	}
	
}
