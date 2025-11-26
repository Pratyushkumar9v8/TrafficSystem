package system;

import java.util.HashMap;
import java.util.Scanner;

import vehicles.*;
import exceptions.*;

public class TrafficSystemAdvanced {

    private static int vehicleCounter = 0;
    private static final HashMap<Integer, Vehicle> vehicleRegistry = new HashMap<>();
    private static final HashMap<Integer, Integer> fineHistory = new HashMap<>();
    private static final Vehicle[] vehicleLog = new Vehicle[100];

    public static void showRules() {
        System.out.println("---- Traffic Rules ----");
        System.out.println("1. Stop at Red");
        System.out.println("2. Slow at Yellow");
        System.out.println("3. Obey Speed Limits");
        System.out.println("4. Emergency vehicles have priority");
        System.out.println("------------------------");
    }

    private static int registerVehicle(Vehicle v) {
        vehicleCounter++;
        v.id = vehicleCounter;
        vehicleRegistry.put(vehicleCounter, v);

        for (int i = 0; i < vehicleLog.length; i++) {
            if (vehicleLog[i] == null) {
                vehicleLog[i] = v;
                break;
            }
        }
        return vehicleCounter;
    }

    private static void validateSpeed(Vehicle v, int limit)
            throws OverSpeedException {

        if (v.speed > limit) {
            throw new OverSpeedException(
                    "Vehicle ID " + v.id + " exceeded speed limit by "
                            + (v.speed - limit) + " km/h.");
        }
    }

    private static int processVehicle(Vehicle v, TrafficSignal signal, int limit) {

        FineCalculator fc = new FineCalculator();
        int fine = 0;

        if (v.isEmergency()) {
            System.out.println(v.type + " is an emergency vehicle. No fine.");
            return 0;
        }

        if (signal.getColor().equals("red") && v.isRunning)
            fine += fc.calculate(FineCalculator.getBaseFine("RED_SIGNAL"));

        if (signal.getColor().equals("yellow") && v.isRunning)
            fine += fc.calculate(FineCalculator.getBaseFine("YELLOW_SIGNAL"));

        try {
            validateSpeed(v, limit);
        } catch (OverSpeedException e) {
            int over = v.speed - limit;
            fine += over * FineCalculator.getBaseFine("OVERSPEED_PER_KM");
            System.out.println("Caught: " + e.getMessage());
        }

        return fine;
    }

    private static void printRegistryReport() {
        System.out.println("--- Registry ---");
        vehicleRegistry.values().forEach(System.out::println);
    }

    private static void showFineHistory() {
        if (fineHistory.isEmpty()) {
            System.out.println("No fines yet.");
            return;
        }
        System.out.println("--- Fine History ---");
        fineHistory.forEach((id, fine) -> System.out.println("Vehicle " + id + " -> Rs " + fine));
    }

    private static void saveFineHistoryToFile() {
        try (java.io.FileOutputStream fos = new java.io.FileOutputStream("data/fine_history.txt")) {

            for (Integer id : fineHistory.keySet()) {
                String line = "Vehicle ID: " + id + " -> Fine: " + fineHistory.get(id) + "\n";
                fos.write(line.getBytes());
            }

            System.out.println("Saved to fine_history.txt");

        } catch (Exception e) {
            System.out.println("Write error: " + e.getMessage());
        }
    }

    private static void readFineHistoryFile() {
        try (java.io.FileInputStream fis = new java.io.FileInputStream("data/fine_history.txt")) {

            int c;
            while ((c = fis.read()) != -1)
                System.out.print((char) c);

        } catch (Exception e) {
            System.out.println("Read error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        showRules();

        while (true) {
            System.out.println("\nMenu:");
            System.out.println("1. Register & Process Vehicle");
            System.out.println("2. View Registry Report");
            System.out.println("3. View Fine History");
            System.out.println("4. Save Fine History to File");
            System.out.println("5. Read Fine History File");
            System.out.println("6. Exit");
            System.out.print("Choice: ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    try {
                        System.out.print("Traffic Signal (red|yellow|green): ");
                        TrafficSignal signal = new TrafficSignal(sc.nextLine());

                        HashMap<Integer, Vehicle> proto = new HashMap<>();
                        proto.put(1, new Car());
                        proto.put(2, new Bike());
                        proto.put(3, new Truck());
                        proto.put(4, new Ambulance());

                        System.out.println("1.Car 2.Bike 3.Truck 4.Ambulance");
                        int typeChoice = Integer.parseInt(sc.nextLine());

                        Vehicle v = proto.get(typeChoice);
                        if (v == null)
                            throw new VehicleNotFoundException("Invalid choice");

                        registerVehicle(v);

                        System.out.print("Running? (yes/no): ");
                        v.isRunning = sc.nextLine().equalsIgnoreCase("yes");

                        int limit = 40;
                        if (v.isRunning) {
                            System.out.print("Speed limit: ");
                            String s = sc.nextLine();
                            if (!s.isEmpty())
                                limit = Integer.parseInt(s);

                            System.out.print("Vehicle speed: ");
                            v.speed = Integer.parseInt(sc.nextLine());
                        }

                        int fine = processVehicle(v, signal, limit);

                        fineHistory.put(v.id, fine);

                        System.out.println("Fine: Rs " + fine);

                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case 2:
                    printRegistryReport();
                    break;

                case 3:
                    showFineHistory();
                    break;

                case 4:
                    saveFineHistoryToFile();
                    break;

                case 5:
                    readFineHistoryFile();
                    break;

                case 6:
                    sc.close();
                    System.out.println("Goodbye!");
                    return;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }
}
