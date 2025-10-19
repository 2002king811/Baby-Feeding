package mi.babyfeedingschedule;

public class BabyFeedingSchedule {
    public static void main(String[] args) {
        // Quantities in liters
        double porridgeAmount = 2.0;
        double milkAmount = 2.0;

        // Cup size and feeding portions
        double cupSize = 0.5;
        double porridgePerFeeding = cupSize / 2; // 0.25 liters
        double milkPerFeeding = cupSize;         // 0.5 liters

        // Feeding intervals in minutes
        int porridgeInterval = 45;
        int milkInterval = 30;

        // Calculate number of feedings
        int porridgeFeedings = (int) (porridgeAmount / porridgePerFeeding);
        int milkFeedings = (int) (milkAmount / milkPerFeeding);

        // Total time (subtracting the last feeding wait time)
        int totalPorridgeTime = (porridgeFeedings - 1) * porridgeInterval;
        int totalMilkTime = (milkFeedings - 1) * milkInterval;

        int totalMinutes = totalPorridgeTime + totalMilkTime;

        // Convert minutes to hours and minutes
        int hours = totalMinutes / 60;
        int minutes = totalMinutes % 60;

        System.out.println("Number of porridge feedings: " + porridgeFeedings);
        System.out.println("Number of milk feedings: " + milkFeedings);
        System.out.println("Total feeding time: " + totalMinutes + " minutes");
        System.out.println("Which is approximately: " + hours + " hours and " + minutes + " minutes.");
    }
}
