package BookMyStayApp;

import java.util.HashMap;
import java.util.Map;

/**
 * CLASS - RoomInventory
 * Use Case 3: Centralized Room Inventory Management
 */
public class RoomInventory {

    /** Stores available room count for each room type. */
    private Map<String, Integer> roomAvailability;

    /**
     * Constructor initializes the inventory with default values.
     */
    public RoomInventory() {
        roomAvailability = new HashMap<>();
        initializeInventory();
    }

    /**
     * Centralizes inventory setup.
     */
    private void initializeInventory() {
        roomAvailability.put("Single Room", 5);
        roomAvailability.put("Double Room", 3);
        roomAvailability.put("Suite Room", 2);
    }

    /**
     * Returns the current availability map.
     * @return map of room type to available count
     */
    public Map<String, Integer> getRoomAvailability() {
        return roomAvailability;
    }

    /**
     * Updates availability for a specific room type.
     * @param roomType the room type to update
     * @param count new availability count
     */
    public void updateAvailability(String roomType, int count) {
        roomAvailability.put(roomType, count);
    }
}
