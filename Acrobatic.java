/*
 * Class: CMSC203
 * Instructor: Huseyin Aygun
 * Description: Represents an acrobatic employee and their job information.
 * Due: 12/06/2026
 * Platform/compiler: Eclipse / Java
 * 
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any source.
 * I have not given my code to any student.
 * 
 * Name: Udhaay Jayachandran
 */

public class Acrobatic extends Person {
	private String job;

	// Constructor
	public Acrobatic(String name, int age, int yearsWorked, String job) {

		// Parent constructor for shared employee details.
		super(name, age, yearsWorked);
		this.job = job;
	}

	public String getJob() {
		return job;
	}

	@Override
	public String toString() {
		// Display the employee information
		return String.format("Name: " + getName() + "\nAge: " + getAge() + "\nYears Worked: " + getYearsWorked() + "\nJob: " + getJob()); 

	}

}
