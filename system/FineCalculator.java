package system;

import java.util.HashMap;

public class FineCalculator {

    private static final HashMap<String, Integer> fineTable = new HashMap<>();

    static {
        fineTable.put("RED_SIGNAL", 50);
        fineTable.put("YELLOW_SIGNAL", 50);
        fineTable.put("OVERSPEED_PER_KM", 1);
    }

    public static int getBaseFine(String key) {
        return fineTable.getOrDefault(key, 0);
    }

    public int calculate(int base) {
        return base;
    }

    public int calculate(int base, int speedFine) {
        return base + speedFine;
    }

    public int calculate(String key, int overSpeedKm) {
        return calculate(
                getBaseFine(key),
                overSpeedKm * getBaseFine("OVERSPEED_PER_KM")
        );
    }
}
