import java.util.*;

class Shipment {
private String trackingId;
private ArrayList<String> checkpoints;

public Shipment(String trackingId) {
    this.trackingId = trackingId;
    checkpoints = new ArrayList<>();
}

public void addCheckpoint(String city) {
    checkpoints.add(city);
}

public void showJourney() {
    System.out.print("Shipment " + trackingId + " -> ");

    for (int i = 0; i < checkpoints.size(); i++) {
        System.out.print(checkpoints.get(i));
        if (i < checkpoints.size() - 1) {
            System.out.print(" -> ");
        }
    }
    System.out.println();
}

}

public class GlobalLogisticsSystem {

public static void main(String[] args) {

    // Step 1: Set for unique tracking IDs
    HashSet<String> trackingIds = new HashSet<>();

    // Step 2: Map for warehouse inventory
    HashMap<String, Map<String, Integer>> warehouses = new HashMap<>();

    String trackingId = "23000930_IoT69";

    if (trackingIds.contains(trackingId)) {
        System.out.println("Duplicate Tracking ID! Shipment rejected.");
        return;
    } else {
        trackingIds.add(trackingId);
        System.out.println("Shipment accepted with Tracking ID: " + trackingId);
    }

    // Create shipment checkpoints
    Shipment shipment = new Shipment(trackingId);
    shipment.addCheckpoint("Bangalore");
    shipment.addCheckpoint("Nagpur");
    shipment.addCheckpoint("Bhopal");
    shipment.addCheckpoint("Pune");
    shipment.addCheckpoint("Delhi");

    // Warehouse inventory
    String warehouseId = "WH-Bangalore";
    warehouses.putIfAbsent(warehouseId, new HashMap<>());

    Map<String, Integer> inventory = warehouses.get(warehouseId);

    inventory.put("Shirts", 20);
    inventory.put("Shoes", 80);
    inventory.put("T-Shirts", 30);

    System.out.println("\nInventory updated for warehouse");
    System.out.println("WH - Bangalore");

    // Shipment audit trail
    System.out.println("\n--- Shipment Audit Trail ---");
    shipment.showJourney();

    // Warehouse inventory display
    System.out.println("\n--- Warehouse Inventory ---");
    System.out.println("Warehouse: WH-Bangalore");

    for (Map.Entry<String, Integer> entry : inventory.entrySet()) {
        System.out.println("Product : " + entry.getKey() +
                ", Quantity : " + entry.getValue());
    }
}

}
