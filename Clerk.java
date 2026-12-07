/*
 * Class: CMSC203
 * Instructor: Huseyin Aygun
 * Description: Represents a circus clerk and their job information.
 * Due: 12/06/2026
 * Platform/compiler: Eclipse / Java
 * 
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any source.
 * I have not given my code to any student.
 * 
 * Name: Udhaay Jayachandran
 */

public class Clerk extends Person {
	private String job;

	// constructor 
	public Clerk(String name, int age, int yearsWorked, String job) {
		//parent constructor
		super(name, age, yearsWorked);
		this.job = job;
	}

	public String getJob() {
		return job;
	}

	@Override
	public String toString() {

		return String.format("Name: " + getName() + "\nAge: " + getAge() + "\nYears Worked: " + getYearsWorked() + "\nJob: " + getJob());   
				
	}
}
