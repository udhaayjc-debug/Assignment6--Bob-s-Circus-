/*
 * Class: CMSC203
 * Instructor: Huseyin Aygun
 * Description: Runs the circus menu and manages animals, people, buildings, and tickets.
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
import java.util.Scanner;

public class CircusDriverApp {
    public static void main(String[] args) {
        Circus circus = new Circus();
        Scanner scanner = new Scanner(System.in);
        boolean exit = false;

        System.out.println("Welcome to Bob's Circus Management System!");

        while (!exit) {
            try {
                // Display menu
                System.out.println("\nMenu:");
                System.out.println("1. Add Animal");
                System.out.println("2. Add Person");
                System.out.println("3. Add Building");
                System.out.println("4. Generate Ticket");
                System.out.println("5. Display All Animals");
                System.out.println("6. Display All Persons");
                System.out.println("7. Display All Buildings");
                System.out.println("8. Sort Animals by Age");
                System.out.println("9. Sort Animals by Name");
                System.out.println("10. Search Animal by Name");
                System.out.println("11. Exit\n");

                System.out.print("Choose an option: ");
              
                // Use validateInput method
                int choice = 0;
                boolean validInput = false;

                // Retry until valid input is received
                while (!validInput) {
                    try {
			  // Read the menu choice.
			  choice = validateInput(scanner);
			  validInput = true;

                    } catch (CustomInputMismatchException e) {
                        // Show the problem and let the user enter another choice.
                        System.out.println(e.getMessage());
                        System.out.print("Choose an option: ");
                    }
                }
   

                switch (choice) {
                    case 1:
                        handleAddAnimal(circus, scanner);
                        break;
                    case 2:
                        handleAddPerson(circus, scanner);
                        break;
                    case 3:
                        handleAddBuilding(circus, scanner);
                        break;
                    case 4:
                        handleGenerateTicket(scanner);
                        break;
                    case 5:
                        System.out.println("Displaying all animals:");
                        System.out.println("---------------------------");
                        circus.displayAllAnimals();
                        break;
                    case 6:
                        System.out.println("Displaying all persons:");
                        System.out.println("---------------------------");
                        circus.displayAllPersons();
                        break;
                    case 7:
                        System.out.println("Displaying all buildings:");
                        System.out.println("---------------------------");
                        circus.displayAllBuildings();
                        break;
                    case 8:
                        System.out.println("Sorting animals by age...");
                        circus.sortAnimalsByAge();
                        System.out.println("Animals sorted by age.");
                        break;
                    case 9:
                        System.out.println("Sorting animals by name...");
                        circus.sortAnimalsByName();
                        System.out.println("Animals sorted by name.");
                        break;                       
                    case 10:
                        System.out.print("Enter the name of the animal to search: ");
                        scanner.nextLine(); // Consume the leftover newline
                        String searchName = scanner.nextLine();
                        circus.searchAnimalByName(searchName);
                        break;
                    case 11:
                        exit = true;
                        System.out.println("Exiting Bob's Circus Management System. Goodbye!\n");
                        break;
                    default:
                        System.out.println("Invalid option. Please choose again.");
                }
       
                } catch (Exception e) {
		            System.out.println("An unexpected error occurred: " + e.getMessage());
		            e.printStackTrace();
                } 
            
        }

        scanner.close();
    }

    
    private static int validateInput(Scanner scanner) throws CustomInputMismatchException {
        try {
             // Read the menu number. 
             return scanner.nextInt();
         } catch (InputMismatchException e) {
             // Remove the invalid input 
             scanner.nextLine();
             throw new CustomInputMismatchException("Invalid input. Please enter a whole number.");
        }
    }
    
    // handleAddAnimal()
    // Ask for animal information 
    private static void handleAddAnimal(Circus circus, Scanner scanner) {
        System.out.println("\nSelect the animal to add:");
        System.out.println("1. Dog\n2. Bird\n3. Horse\n4. Lion");
        System.out.print("Enter your choice: ");
        int choice = scanner.nextInt();
        scanner.nextLine();
        if (choice < 1 || choice > 4) {
            System.out.println("Invalid animal choice.");
            return;
        }
        System.out.print("Enter animal name: ");
        String name = scanner.nextLine();
        System.out.print("Enter animal age: ");
        int age = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter animal color: ");
        String color = scanner.nextLine();
        Animal animal;
        String species;
        switch (choice) {
            case 1: species = "Dog"; animal = new Dog(name, age, species, color); break;
            case 2: species = "Bird"; animal = new Bird(name, age, species, color); break;
            case 3: species = "Horse"; animal = new Horse(name, age, species, color); break;
            default: species = "Lion"; animal = new Lion(name, age, species, color);
        }
        circus.addAnimal(animal);
        System.out.println(species + " added successfully!");
    }
	
    // handleAddPerson()
    // Create a clerk or an acrobatic employee .
    private static void handleAddPerson(Circus circus, Scanner scanner) {
        System.out.println("\nSelect the person to add:");
        System.out.println("1. Clerk\n2. Acrobatic");
        System.out.print("Enter your choice: ");
        int choice = scanner.nextInt();
        scanner.nextLine();
        if (choice < 1 || choice > 2) {
            System.out.println("Invalid person choice.");
            return;
        }
        System.out.print("Enter person name: ");
        String name = scanner.nextLine();
        System.out.print("Enter person age: ");
        int age = scanner.nextInt();
        System.out.print("Enter years worked: ");
        int yearsWorked = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter job: ");
        String job = scanner.nextLine();
        Person person;
        if (choice == 1) {
            person = new Clerk(name, age, yearsWorked, job);
        } else {
            person = new Acrobatic(name, age, yearsWorked, job);
        }
        circus.addPerson(person);
        System.out.println((choice == 1 ? "Clerk" : "Acrobatic") + " added successfully!");
    }
	
    // handleAddBuilding()
    // Read building dimensions and create the selected building object.
    private static void handleAddBuilding(Circus circus, Scanner scanner) {
        System.out.println("\nSelect the type of building to add:");
        System.out.println("1. Arena\n2. Ticketing Office");
        System.out.print("Enter your choice: ");
        int choice = scanner.nextInt();
        scanner.nextLine();
        if (choice < 1 || choice > 2) {
            System.out.println("Invalid building choice.");
            return;
        }
        System.out.print("Enter building color: ");
        String color = scanner.nextLine();
        System.out.print("Enter building length: ");
        double length = scanner.nextDouble();
        System.out.print("Enter building width: ");
        double width = scanner.nextDouble();
        scanner.nextLine();
        Building building;
        if (choice == 1) {
            building = new Arena(color, length, width);
        } else {
            building = new TicketingOffice(color, length, width);
        }
        circus.addBuilding(building);
        System.out.println(building.getBuildingType() + " added successfully!");
    }



    private static void handleGenerateTicket(Scanner scanner) {
        double totalAmount = 0;
        double basePrice;
        StringBuilder ticketDetails = new StringBuilder();
        boolean addMoreTickets = true;

        System.out.print("\nEnter ticket base price: ");
        basePrice = scanner.nextDouble();
        scanner.nextLine();

        ticketDetails.append(String.format("Regular ticket price: $%.2f%n%n", basePrice));

        while (addMoreTickets) {
            // Select day of the week
            System.out.println("\nSelect day of the week:");
            for (int i = 0; i < DayOfWeek.values().length; i++) {
                DayOfWeek day = DayOfWeek.values()[i];
                if (day.getDiscount() > 0) {
                    System.out.printf("%d. %s (%.0f%% discount)%n", i + 1, day, day.getDiscount() * 100);
                } else {
                    System.out.printf("%d. %s%n", i + 1, day);
                }
            }
            System.out.print("\nEnter your choice: ");
            int dayChoice = scanner.nextInt();
            scanner.nextLine();

            if (dayChoice < 1 || dayChoice > DayOfWeek.values().length) {
                System.out.println("Invalid choice. Please select a valid day.");
                continue;
            }

            DayOfWeek selectedDay = DayOfWeek.values()[dayChoice - 1];
            double dayDiscount = selectedDay.getDiscount();

            // Select customer type
            System.out.println("\nEnter customer type:");
            System.out.println("1. Child (10% discount)");
            System.out.println("2. Student (10% discount)");
            System.out.println("3. Adult");
            System.out.println("4. Senior (5% discount)");
            System.out.print("\nEnter your choice: ");
            int customerType = scanner.nextInt();
            scanner.nextLine();

            double customerDiscount = 0.0;
            String customerTypeName = "";
            switch (customerType) {
                case 1:
                    customerDiscount = 0.10;
                    customerTypeName = "child";
                    break;
                case 2:
                    customerDiscount = 0.10;
                    customerTypeName = "student";
                    break;
                case 3:
                    customerTypeName = "adult";
                    break;
                case 4:
                    customerDiscount = 0.05;
                    customerTypeName = "senior";
                    break;
                default:
                    System.out.println("Invalid customer type. Please try again.");
                    continue;
            }

            // Select seat location
            System.out.println("\nSeat Location in the Arena:");
            System.out.println("1. Lower level");
            System.out.println("2. T-level (double ticket price)");
            System.out.println("3. Upper level (5% discount)");
            System.out.print("\nEnter your choice: ");
            int seatLocation = scanner.nextInt();
            scanner.nextLine();

            double seatMultiplier = (seatLocation == 2) ? 2.0 : 1.0;
            double seatDiscount = (seatLocation == 3) ? 0.05 : 0.0;

            System.out.print("Enter number of tickets: ");
            int numberOfTickets = scanner.nextInt();
            scanner.nextLine();

            // Calculate discounts and total price for this batch of tickets
            // Each discount is based on the adjusted seat price.
            double seatPrice = basePrice * seatMultiplier;
            double finalPrice = seatPrice * (1 - dayDiscount - customerDiscount - seatDiscount);
            double groupTotal = finalPrice * numberOfTickets;

            // Add to total amount
            totalAmount += groupTotal;

            // Append details of this batch to the ticket details
            ticketDetails.append(String.format("%d %s $%.2f (Day: %s",
                    numberOfTickets, customerTypeName, groupTotal, selectedDay));
            if (dayDiscount > 0) {
                ticketDetails.append(String.format(", Day Discount: %.0f%%", dayDiscount * 100));
            }
            if (customerDiscount > 0) {
                ticketDetails.append(String.format(", Customer Type Discount: %.0f%%", customerDiscount * 100));
            }

            // Append details of this batch to the ticket details
            // Finish the ticket details.
            if (seatDiscount > 0) {
                ticketDetails.append(", Seat Discount: 5%");
            }
            ticketDetails.append(")\n");

            // Ask user to add more tickets
            System.out.print("\nDo you want to add more tickets? (y/n): ");
            String response = scanner.nextLine().trim().toLowerCase();
            addMoreTickets = response.equals("y");
        }

        // Display ticket calculation details
        System.out.println("\nTicket Calculation Details:");
        System.out.println("---------------------------");
        System.out.println(ticketDetails);

        // Display final total amount
        System.out.printf("Final Total Amount: $%.2f%n", totalAmount);
        System.out.println("Enjoy the show!");
    }


   
}
