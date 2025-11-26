package vehicles;

import interfaces.TrafficActions;

public abstract class Vehicle implements TrafficActions {
    public String type;
    public boolean isRunning;
    public Integer speed;
    public int id;

    public Vehicle(String type) {
        this.type = type;
        this.isRunning = false;
        this.speed = 0;
    }

    public Vehicle(String type, int speed) {
        this.type = type;
        this.isRunning = speed > 0;
        this.speed = speed;
    }

    public abstract boolean isEmergency();

    @Override
    public void stop() {
        this.isRunning = false;
        this.speed = 0;
        System.out.println(type + " stopped.");
    }

    @Override
    public void go() {
        this.isRunning = true;
        System.out.println(type + " is moving.");
    }

    @Override
    public String toString() {
        return "[ID:" + id + "] " + type + " | Running: " + isRunning + " | Speed: " + speed;
    }
}
