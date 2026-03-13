package BookMyStayApp;

/**
 * MAIN CLASS - UseCase4RoomSearch
 * Demonstrates how guests can view available rooms without modifying inventory.
 */
public class UseCase4RoomSearch {

    public static void main(String[] args) {
        // Step 1: Initialize existing components
        RoomInventory inventory = new RoomInventory();
        SingleRoom single = new SingleRoom();
        DoubleRoom doubleRm = new DoubleRoom();
        SuiteRoom suite = new SuiteRoom();

        // Step 2: Initialize the new search service
        RoomSearchService searchService = new RoomSearchService();

        // Step 3: Perform the search
        // The system enforces read-only access by design
        searchService.searchAvailableRooms(inventory, single, doubleRm, suite);
    }
}
