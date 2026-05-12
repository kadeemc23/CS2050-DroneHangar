// PriorityDrone class - extends Drone, represents a priority drone

public class PriorityDrone extends Drone {

    public PriorityDrone(String manufacturer, int year, double payloadKg) {
        super(manufacturer, year, payloadKg);
    }

    @Override
    public String getTypeName() {
        return "Priority Drone";  // different from StandardDrone
    }

    @Override
    public String getTypeCode() {
        return "P";  // different from StandardDrone
    }
}