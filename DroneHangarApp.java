// DroneHangarApp class - this is the main class, it runs the menu
// made by [kadeem]
 
import java.util.Scanner;
 
public class DroneHangarApp {
 
	public static void main(String[] args) {
 
		Scanner scanner = new Scanner(System.in);
		DroneHangar hangar = new DroneHangar();
		boolean running = true;
 
		while (running == true) {
 
			// print the menu
			System.out.println("\n=== Drone Hangar Menu ===");
			System.out.println("1. Load Drones from CSV");
			System.out.println("2. Display Hangar Inventory");
			System.out.println("3. Search Drones (Manufacturer & Type)");
			System.out.println("4. View Inventory Sorted by Payload (Manual Sort)");
			System.out.println("5. View Inventory Sorted by Year (Manual Sort)");
			System.out.println("6. Count Drones by Manufacturer");
			System.out.println("7. Exit");
 
			// get the users choice
			int choice = getMenuChoice(scanner);
 
			switch (choice) {
				case 1:
					System.out.print("Enter CSV file name: ");
					String filename = scanner.nextLine().trim();
					DroneCSVLoader.loadFromFile(filename, hangar);
					break;
				case 2:
					hangar.displayInventory();
					break;
				case 3:
					System.out.print("Enter manufacturer: ");
					String manufacturer = scanner.nextLine().trim();
					String typeCode = getDroneType(scanner);
					hangar.searchByManufacturerAndType(manufacturer, typeCode);
					break;
				case 4:
					hangar.displaySortedByPayload();
					break;
				case 5:
					hangar.displaySortedByYear();
					break;
				case 6:
					System.out.print("Enter manufacturer to count: ");
					String manu = scanner.nextLine().trim();
					hangar.displayCountByManufacturer(manu);
					break;
				case 7:
					System.out.println("Exiting program. Goodbye!");
					running = false;
					break;
			}
		}
 
		scanner.close();
	}
 
	// this method keeps asking until the user enters a valid number 1-7
	public static int getMenuChoice(Scanner scanner) {
		int choice = 0;
		boolean valid = false;
 
		while (valid == false) {
			System.out.print("Enter your choice (1-7): ");
 
			if (scanner.hasNextInt()) {
				choice = scanner.nextInt();
				scanner.nextLine();
 
				if (choice >= 1 && choice <= 7) {
					valid = true;
				} else {
					System.out.println("Invalid input. Please enter a number between 1 and 7.");
				}
			} else {
				System.out.println("Invalid input. Enter an integer.");
				scanner.nextLine();
			}
		}
 
		return choice;
	}
 
	// this method asks the user for drone type and validates it
	public static String getDroneType(Scanner scanner) {
		String typeCode = "";
		boolean valid = false;
 
		while (valid == false) {
			System.out.print("Enter drone type (Standard/Priority): ");
			String input = scanner.nextLine().trim();
 
			if (input.equalsIgnoreCase("Standard")) {
				typeCode = "S";
				valid = true;
			} else if (input.equalsIgnoreCase("Priority")) {
				typeCode = "P";
				valid = true;
			} else {
				System.out.println("Invalid type. Please enter Standard or Priority.");
			}
		}
 
		return typeCode;
	}
 
}