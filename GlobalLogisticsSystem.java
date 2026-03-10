import java.util.*;

// Supporting class to make the code functional
class Shipment {
    private String trackingId;
    private List<String> journey = new ArrayList<>();

    public Shipment(String trackingId) {
        this.trackingId = trackingId;
    }

    public void addCheckpoint(String location) {
        journey.add(location);
    }

    public void showJourney() {
        System.out.println("Shipment " + trackingId + ": " + String.join(" -> ", journey));
    }
}

public class GlobalLogisticsSystem {

    public static void main(String[] args) {

        // Step 1: Set for unique tracking IDs
        HashSet<String> trackingIds = new HashSet<>();

        // Step 2: Map for warehouse inventory
        HashMap<String, Map<String, Integer>> warehouses = new HashMap<>();

        String trackingId = "23070930_IoT69";

        // Check for duplicate tracking ID
        if (trackingIds.contains(trackingId)) {
            System.out.println("Duplicate Tracking ID! Shipment rejected.");
            return;
        } else {
            trackingIds.add(trackingId);
            System.out.println("Shipment accepted with Tracking ID: " + trackingId);
        }

        // Create shipment and add checkpoints
        Shipment shipment = new Shipment(trackingId);
        shipment.addCheckpoint("Bangalore");
        shipment.addCheckpoint("Nagpur");
        shipment.addCheckpoint("Bhandara");
        shipment.addCheckpoint("Pauni");
        shipment.addCheckpoint("Kodurli");

        // Warehouse inventory handling
        String warehouseId = "WH-Bangalore";
        warehouses.putIfAbsent(warehouseId, new HashMap<>());

        Map<String, Integer> inventory = warehouses.get(warehouseId);

        // Adding products
        inventory.put("Shirts", inventory.getOrDefault("Shirts", 0) + 20);
        inventory.put("T-Shirts", inventory.getOrDefault("T-Shirts", 0) + 30);
        inventory.put("Shoes", inventory.getOrDefault("Shoes", 0) + 50);

        System.out.println("Inventory updated for warehouse: " + warehouseId);

        // Display shipment journey
        System.out.println("\n--- Shipment Audit Trail ---");
        shipment.showJourney();

        // Display warehouse inventory
        System.out.println("\n--- Warehouse Inventory ---");
        for (String wh : warehouses.keySet()) {
            System.out.println("Warehouse: " + wh);
            for (Map.Entry<String, Integer> entry : warehouses.get(wh).entrySet()) {
                System.out.println(" Product: " + entry.getKey() +
                        ", Quantity: " + entry.getValue());
            }
        }
    }
}
