// StandardDrone class - extends Drone, represents a standard drone
public class StandardDrone extends Drone {
	public StandardDrone(String manufacturer, int year, double payloadKg) {
	    super(manufacturer, year, payloadKg);
	}
	@Override
	public String getTypeName() {

		return "Standard Drone";
	}

	@Override
	public String getTypeCode() {
	
		return "S";
	}

}
