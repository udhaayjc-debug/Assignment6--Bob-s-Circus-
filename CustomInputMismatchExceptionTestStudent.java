/*
 * Class: CMSC203
 * Instructor: Huseyin Aygun
 * Description: Tests the CustomInputMismatchException class using JUnit.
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

public class CustomInputMismatchExceptionTestStudent {
	
    @Test
    //Checks normal methods 
    public void testBasicBehavior() {
        CustomInputMismatchException problem = new CustomInputMismatchException("Wrong input");
        assertEquals("Wrong input", problem.getMessage());
        assertTrue(problem instanceof java.util.InputMismatchException);
    }
}
