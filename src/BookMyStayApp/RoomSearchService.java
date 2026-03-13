package BookMyStayApp;

import java.util.Map;

/**
 * CLASS - RoomSearchService
 * Use Case 4: Room Search & Availability Check
 */
public class RoomSearchService {

    /**
     * Displays available rooms along with their details and pricing.
     * This method performs read-only access to inventory and room data.
     */
    public void searchAvailableRooms(
            RoomInventory inventory,
            Room singleRoom,
            Room doubleRoom,
            Room suiteRoom) {

        Map<String, Integer> availability = inventory.getRoomAvailability();

        System.out.println("--- Searching for Available Rooms ---\n");

        // Check and display Single Room availability
        if (availability.getOrDefault("Single Room", 0) > 0) {
            System.out.println("Single Room is AVAILABLE:");
            singleRoom.displayRoomDetails();
            System.out.println("Stock remaining: " + availability.get("Single Room"));
            System.out.println("------------------------------------");
        }

        // Check and display Double Room availability
        if (availability.getOrDefault("Double Room", 0) > 0) {
            System.out.println("Double Room is AVAILABLE:");
            doubleRoom.displayRoomDetails();
            System.out.println("Stock remaining: " + availability.get("Double Room"));
            System.out.println("------------------------------------");
        }

        // Check and display Suite Room availability
        if (availability.getOrDefault("Suite Room", 0) > 0) {
            System.out.println("Suite Room is AVAILABLE:");
            suiteRoom.displayRoomDetails();
            System.out.println("Stock remaining: " + availability.get("Suite Room"));
            System.out.println("------------------------------------");
        }
    }
}