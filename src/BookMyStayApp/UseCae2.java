package BookMyStayApp;
public class UseCae2 {

    public static void main(String[] args) {
        // Since Room is abstract, we create a specific type of room
        // Here we initialize: 2 beds, 350 sq ft, $150.0 per night
        StandardRoom myRoom = new StandardRoom(2, 350, 150.0,10);

        System.out.println("--- Hotel Booking System: Use Case 2 ---");

        // Calling the method defined in the abstract Room class
        myRoom.displayRoomDetails();
    }
}

class StandardRoom extends Room {
    // We add 'int availability' to the parameters here
    public StandardRoom(int numberOfBeds, int squareFeet, double pricePerNight, int availability) {
        // Now 'availability' is a known variable we can pass up
        super(numberOfBeds, squareFeet, pricePerNight, availability);
    }
}