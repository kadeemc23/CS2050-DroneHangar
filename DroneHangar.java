// DroneHangar class - this class holds all the drones in an arraylist
// made by [kadeem]

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.Queue;

public class DroneHangar {

	private ArrayList<Drone> inventory;
	private HashMap<String, Drone> droneMap;
	private int idCounter;
	private Queue<Drone> maintenanceQueue;

	public DroneHangar() {
	    inventory = new ArrayList<Drone>();
	    droneMap = new HashMap<String, Drone>();
	    idCounter = 1000;
	    maintenanceQueue = new LinkedList<Drone>();
	}

	public ArrayList<Drone> getInventory() {
		return inventory;
	}

	public HashMap<String, Drone> getDroneMap() {
	    return droneMap;
	}

	public boolean addDrone(Drone drone) {
	    boolean isDuplicate = false;
	    for (int i = 0; i < inventory.size(); i++) {
	        if (inventory.get(i).equals(drone)) {
	            isDuplicate = true;
	        }
	    }
	    if (isDuplicate == false) {
	        String id = "D" + idCounter;
	        idCounter++;
	        drone.setDroneId(id);
	        inventory.add(drone);
	        droneMap.put(id, drone);
	        return true;
	    } else {
	        return false;
	    }
	}

	public void displayInventory() {
		if (inventory.size() == 0) {
			System.out.println("No drones in the hangar.");
		} else {
			for (int i = 0; i < inventory.size(); i++) {
				System.out.println(inventory.get(i));
			}
		}
	}

	public ArrayList<Drone> searchByManufacturerAndType(String manufacturer, String typeCode) {
	    ArrayList<Drone> results = new ArrayList<Drone>();
	    for (int i = 0; i < inventory.size(); i++) {
	        Drone d = inventory.get(i);
	        if (d.getManufacturer().equalsIgnoreCase(manufacturer) && d.getTypeCode().equalsIgnoreCase(typeCode)) {
	            results.add(d);
	        }
	    }
	    return results;
	}

	public ArrayList<Drone> getSortedByPayload() {
	    ArrayList<Drone> copy = new ArrayList<Drone>(inventory);
	    Collections.sort(copy, new Comparator<Drone>() {
	        public int compare(Drone a, Drone b) {
	            return Double.compare(a.getPayloadKg(), b.getPayloadKg());
	        }
	    });
	    return copy;
	}

	public ArrayList<Drone> getSortedByYear() {
	    ArrayList<Drone> copy = new ArrayList<Drone>(inventory);
	    Collections.sort(copy, new Comparator<Drone>() {
	        public int compare(Drone a, Drone b) {
	            return Integer.compare(a.getYear(), b.getYear());
	        }
	    });
	    return copy;
	}

	public int countByManufacturer(String manufacturer) {
		int count = 0;
		for (int i = 0; i < inventory.size(); i++) {
			if (inventory.get(i).getManufacturer().equalsIgnoreCase(manufacturer)) {
				count++;
			}
		}
		return count;
	}

	public void addToMaintenance(String droneId) {
	    Drone drone = droneMap.get(droneId);
	    if (drone != null) {
	        maintenanceQueue.add(drone);
	        System.out.println(droneId + " added to maintenance queue.");
	    } else {
	        System.out.println("Drone not found: " + droneId);
	    }
	}

	public Drone processNextMaintenance() {
	    return maintenanceQueue.poll();
	}

	public Drone peekNextMaintenance() {
	    return maintenanceQueue.peek();
	}

	public int getMaintenanceQueueSize() {
	    return maintenanceQueue.size();
	}

}