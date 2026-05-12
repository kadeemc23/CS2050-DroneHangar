// DroneCSVLoader class - this class reads the csv file and loads drones
// made by [kadeem]
 
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
 
public class DroneCSVLoader {
 
	// this method reads the file and adds drones to the hangar
	public static void loadFromFile(String filename, DroneHangar hangar) {
 
		BufferedReader reader;
 
		try {
			reader = new BufferedReader(new FileReader(filename));
		} catch (FileNotFoundException e) {
			System.out.println("Error: File not found: " + filename);
			return;
		}
 
		String line;
		int lineNumber = 0;
		boolean running = true;
 
		try {
			while (running) {
				line = reader.readLine();
 
				// if line is null we reached the end of the file
				if (line == null) {
					running = false;
				} else {
					lineNumber++;
 
					// skip the header line
					if (lineNumber == 1 && line.trim().equalsIgnoreCase("type,manufacturer,year,payloadKg")) {
						// do nothing, just skip it
					} else {
						processLine(line, lineNumber, hangar);
					}
				}
			}
			reader.close();
 
		} catch (IOException e) {
			System.out.println("Error reading file: " + e.getMessage());
		}
	}
 
	// this method takes one line from the csv and tries to make a drone from it
	private static void processLine(String line, int lineNumber, DroneHangar hangar) {
 
		// skip blank lines
		if (line.trim().isEmpty()) {
			return;
		}
 
		// split the line by comma
		String[] parts = line.split(",");
 
		// check if we have exactly 4 fields
		if (parts.length != 4) {
			System.out.println("Error: Expected 4 fields at line " + lineNumber + ": " + line.trim());
			return;
		}
 
		String typeCode = parts[0].trim();
		String manufacturer = parts[1].trim();
		String yearStr = parts[2].trim();
		String payloadStr = parts[3].trim();
 
		// check if the type is valid
		if (typeCode.equalsIgnoreCase("S") == false && typeCode.equalsIgnoreCase("P") == false) {
			System.out.println("Error: Invalid type at line " + lineNumber + ": " + line.trim());
			return;
		}
 
		// try to parse the year
		int year;
		try {
			year = Integer.parseInt(yearStr);
		} catch (NumberFormatException e) {
			System.out.println("Error: Invalid number at line " + lineNumber + ": " + line.trim());
			return;
		}
 
		// try to parse the payload
		double payload;
		try {
			payload = Double.parseDouble(payloadStr);
		} catch (NumberFormatException e) {
			System.out.println("Error: Invalid number at line " + lineNumber + ": " + line.trim());
			return;
		}
 
		// create the right type of drone
		Drone drone;
		if (typeCode.equalsIgnoreCase("S")) {
			drone = new StandardDrone(manufacturer, year, payload);
		} else {
			drone = new PriorityDrone(manufacturer, year, payload);
		}
 
		// add to hangar, addDrone returns false if its a duplicate
		boolean added = hangar.addDrone(drone);
		if (added == false) {
			System.out.println("Error: Duplicate drone not added: " + drone);
		}
	}
 
}