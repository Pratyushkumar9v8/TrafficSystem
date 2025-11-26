package vehicles;

public class Truck extends Vehicle {
    public Truck() { super("Truck"); }
    public Truck(int speed) { super("Truck", speed); }

    @Override
    public boolean isEmergency() { return false; }
}
