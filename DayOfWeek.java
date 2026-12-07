/*
 * Class: CMSC203
 * Instructor: Huseyin Aygun
 * Description: Stores days of the week and their ticket discount amounts.
 * Due: 12/06/2026
 * Platform/compiler: Eclipse / Java
 * 
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any source.
 * I have not given my code to any student.
 * 
 * Name: Udhaay Jayachandran
 */

//Weekdays have 10% discount, weekends have no discount
public enum DayOfWeek {

	// A 10 percent discount is available on weekdays.
	MONDAY(0.10), TUESDAY(0.10), WEDNESDAY(0.10), THURSDAY(0.10), FRIDAY(0.10), SATURDAY(0.0), SUNDAY(0.0);

    private final double discount; // instance variable

    //Constructor for the DayOfWeek enum
    DayOfWeek(double discount) {
        this.discount = discount;
    }

    //Public method provides access to the discount value associated with a specific enum constant.
    public double getDiscount() {
        return discount;
    }
}
