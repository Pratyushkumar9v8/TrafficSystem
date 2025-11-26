package vehicles;

public class Bike extends Vehicle {
    public Bike() { super("Bike"); }
    public Bike(int speed) { super("Bike", speed); }
    
    @Override
    public boolean isEmergency() { return false; }
}
