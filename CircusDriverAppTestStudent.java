/*
 * Class: CMSC203
 * Instructor: Huseyin Aygun
 * Description: Tests the CircusDriverApp class using JUnit.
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


public class CircusDriverAppTestStudent {
	
    @Test
    // Checks normal methods 
    public void testBasicBehavior() {
        java.io.InputStream savedInput = System.in;
        java.io.PrintStream savedOutput = System.out;
        java.io.ByteArrayOutputStream output = new java.io.ByteArrayOutputStream();
        try {
            String choices = "4\n20\n1\n1\n1\n2\nn\n11\n";
            System.setIn(new java.io.ByteArrayInputStream(choices.getBytes()));
            System.setOut(new java.io.PrintStream(output));
            CircusDriverApp.main(new String[0]);
        } finally {
            System.setIn(savedInput);
            System.setOut(savedOutput);
        }
        assertTrue(output.toString().contains("Final Total Amount: $32.00"));
    }
}
