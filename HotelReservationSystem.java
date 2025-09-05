import java.util.Scanner;
import java.util.ArrayList;

class Room {
    int roomNumber;
    String type;
    boolean isBooked;

    Room(int roomNumber, String type) {
        this.roomNumber = roomNumber;
        this.type = type;
        this.isBooked = false;
    }
}

public class HotelReservationSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Room> rooms = new ArrayList<>();

        rooms.add(new Room(101, "Standard"));
        rooms.add(new Room(102, "Deluxe"));
        rooms.add(new Room(103, "Suite"));

        System.out.println("===== Hotel Reservation System =====");
        boolean running = true;

        while (running) {
            System.out.println("\n1. View Rooms\n2. Book Room\n3. Cancel Booking\n4. Exit");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Room Status:");
                    for (Room r : rooms) {
                        System.out.println(r.roomNumber + " - " + r.type + " - " + (r.isBooked ? "Booked" : "Available"));
                    }
                    break;

                case 2:
                    System.out.print("Enter room number to book: ");
                    int bookRoom = sc.nextInt();
                    boolean booked = false;
                    for (Room r : rooms) {
                        if (r.roomNumber == bookRoom && !r.isBooked) {
                            r.isBooked = true;
                            System.out.println("Room " + r.roomNumber + " booked successfully!");
                            booked = true;
                            break;
                        }
                    }
                    if (!booked) {
                        System.out.println("Room not available!");
                    }
                    break;

                case 3:
                    System.out.print("Enter room number to cancel booking: ");
                    int cancelRoom = sc.nextInt();
                    boolean cancelled = false;
                    for (Room r : rooms) {
                        if (r.roomNumber == cancelRoom && r.isBooked) {
                            r.isBooked = false;
                            System.out.println("Booking for Room " + r.roomNumber + " cancelled.");
                            cancelled = true;
                            break;
                        }
                    }
                    if (!cancelled) {
                        System.out.println("Invalid room or not booked!");
                    }
                    break;

                case 4:
                    running = false;
                    System.out.println("Exiting system...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        }
        sc.close();
    }
}
