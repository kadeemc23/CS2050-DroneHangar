// Drone class - this is the parent class for all drones
// made by [Kadeem]

public abstract class Drone {

	// variables for the drone
	private String manufacturer;
	private int year;
	private double payloadKg;  // this is the weight it can carry
    private String droneId; // uniqueID assigned when added to hanger
 
   
    
	// constructor
	public Drone(String manufacturer, int year, double payloadKg) {
		this.manufacturer = manufacturer;
		this.year = year;
		this.payloadKg = payloadKg;
	}

	// getters
	public String getManufacturer() {
		return manufacturer;
	}

	public int getYear() {
		return year;
	}

	public double getPayloadKg() {
		return payloadKg;
	}
	
	public String getDroneId() {
	    	return droneId;
	    }
	    
	    public void setDroneId(String droneId) {
	    	this.droneId = droneId;
	    }
	    
	    
	// these methods will be in the subclasses
	public abstract String getTypeName();

	public abstract String getTypeCode();

	// toString to print the drone info
	@Override
	public String toString() {
	    String result = droneId + " | " + getTypeName() + " - " + manufacturer + " | Year: " + year + " | Payload: " + payloadKg + " kg";
	    return result;
	}
	// this checks if two drones are the same
		@Override
		public boolean equals(Object obj) {
			if (obj instanceof Drone) {
				Drone other = (Drone) obj;
				if (this.getTypeCode().equals(other.getTypeCode()) 
					&& this.manufacturer.equalsIgnoreCase(other.manufacturer)
					&& this.year == other.year
					&& this.payloadKg == other.payloadKg) {
					return true;
				}
			}
			return false;
		}

}

















