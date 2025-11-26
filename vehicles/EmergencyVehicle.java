package vehicles;

public class EmergencyVehicle extends Vehicle {

    public EmergencyVehicle(String type) {
        super(type);
    }

    public EmergencyVehicle(String type, int speed) {
        super(type, speed);
    }

    @Override
    public boolean isEmergency() {
        return true;
    }
}
