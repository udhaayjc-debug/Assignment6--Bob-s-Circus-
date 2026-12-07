/*
 * Class: CMSC203
 * Instructor: Huseyin Aygun
 * Description: Tests the TicketingOffice class using JUnit.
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


public class TicketingOfficeTestStudent {
    
	@Test
	//Checks normal methods
    public void testBasicBehavior() {
        TicketingOffice office = new TicketingOffice("White", 10, 5);
        assertEquals("Ticketing Office", office.getBuildingType());
        office.setSize(20, 8);
        office.setColor("Green");
        office.setBuildingType("Office");
        assertEquals(20.0, office.getLength(), 0.001);
        assertEquals(8.0, office.getWidth(), 0.001);
        assertEquals("Green", office.getColor());
        assertTrue(office.toString().contains("Office"));
    }
}
