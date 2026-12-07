/*
 * Class: CMSC203
 * Instructor: Huseyin Aygun
 * Description: Handles invalid user input with a custom exception.
 * Due: 12/06/2026
 * Platform/compiler: Eclipse / Java
 * 
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any source.
 * I have not given my code to any student.
 * 
 * Name: Udhaay Jayachandran
 */

import java.util.InputMismatchException;


public class CustomInputMismatchException extends InputMismatchException {
	
	// Custom exception class for input mismatches
    public CustomInputMismatchException() {
        super("Please enter a valid number.");
    }

    public CustomInputMismatchException(String message) {
        super(message);
    }
}
