/*
 * Class: CMSC203
 * Instructor: Huseyin Aygun
 * Description: Stores the ticketing office building size, color, and building type.
 * Due: 12/06/2026
 * Platform/compiler: Eclipse / Java
 * 
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any source.
 * I have not given my code to any student.
 * 
 * Name: Udhaay Jayachandran
 */

public class TicketingOffice implements Building {
	//instance variables
    private String color;
    private double length;
    private double width;
    private String buildingType;

    //constructor
    public TicketingOffice(String color, double length, double width) {
        this.color = color;
        this.length = length;
        this.width = width;
        this.buildingType = "Ticketing Office";
    }

    // Updates both dimensions together.
    @Override
    public void setSize(double length, double width) {
        this.length = length;
        this.width = width;
    }

    @Override
    public double getLength() { return length; }

    @Override
    public double getWidth() { return width; }

    @Override
    public void setColor(String color) { this.color = color; }

    @Override
    public String getColor() { return color; }

    @Override
    public void setBuildingType(String type) { this.buildingType = type; }

    @Override
    public String getBuildingType() { return buildingType; }

    @Override
    public String toString() {
        return "Building Type: " + buildingType + "\nColor: " + color
                + "\nSize: " + length + " x " + width;
    }
}
