package BookMyStayApp;

import java.util.Map;

/**
 * MAIN CLASS - UseCase3InventorySetup
 * Demonstrates how room availability is managed centrally.
 */
public class UseCse3InventorySetup {

    public static void main(String[] args) {
        // Step 1: Initialize the centralized inventory
        RoomInventory inventory = new RoomInventory();

        // Step 2: Create room objects to get pricing/characteristics
        SingleRoom single = new SingleRoom();
        DoubleRoom doubleRm = new DoubleRoom();
        SuiteRoom suite = new SuiteRoom();

        System.out.println("=== Use Case 3: Centralized Inventory System ===\n");

        // Step 3: Loop through the inventory and display details
        for (Map.Entry<String, Integer> entry : inventory.getRoomAvailability().entrySet()) {
            String roomType = entry.getKey();
            int count = entry.getValue();

            System.out.println("Room Type: " + roomType);
            System.out.println("Current Stock: " + count);

            // Logic to match inventory name to room object characteristics
            if (roomType.equals("Single Room")) single.displayRoomDetails();
            else if (roomType.equals("Double Room")) doubleRm.displayRoomDetails();
            else if (roomType.equals("Suite Room")) suite.displayRoomDetails();

            System.out.println("-------------------------------------------");
        }
    }
}
