package vehicles;

public class Car extends Vehicle {
    public Car() { super("Car"); }
    public Car(int speed) { super("Car", speed); }
    
    @Override
    public boolean isEmergency() { return false; }
}
