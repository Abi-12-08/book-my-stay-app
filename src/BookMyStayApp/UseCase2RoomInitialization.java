package BookMyStayApp;

public class UseCase2RoomInitialization {
    public static void main(String[] args) {
        System.out.println("Hotel Room Initialization\n");

        System.out.println("Single Room:");
        new SingleRoom().displayRoomDetails();

        System.out.println("\nDouble Room:");
        new DoubleRoom().displayRoomDetails();

        System.out.println("\nSuite Room:");
        new SuiteRoom().displayRoomDetails();
    }
}