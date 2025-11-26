package system;

import exceptions.InvalidSignalException;

public class TrafficSignal {
    private String color;

    public TrafficSignal(String color) throws InvalidSignalException {
        if (color == null)
            throw new InvalidSignalException("Signal cannot be null.");

        this.color = color.trim().toLowerCase();
        if (!color.matches("red|yellow|green"))
            throw new InvalidSignalException("Invalid signal color: " + color);
    }

    public String getColor() {
        return color;
    }

    public void showMessage() {
        switch (color) {
            case "red":
                System.out.println("Signal: RED → Stop immediately!");
                break;
            case "yellow":
                System.out.println("Signal: YELLOW → Slow down.");
                break;
            case "green":
                System.out.println("Signal: GREEN → You can go.");
                break;
        }
    }
}
