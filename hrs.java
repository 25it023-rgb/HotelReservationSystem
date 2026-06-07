import java.io.*;
import java.util.*;

class Room {
    private int roomNumber;
    private String category;
    private boolean available;

    public Room(int roomNumber, String category) {
        this.roomNumber = roomNumber;
        this.category = category;
        this.available = true;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public String getCategory() {
        return category;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean status) {
        available = status;
    }

    @Override
    public String toString() {
        return "Room " + roomNumber + " (" + category + ")";
    }
}

class Booking {
    private String customerName;
    private Room room;

    public Booking(String customerName, Room room) {
        this.customerName = customerName;
        this.room = room;
    }

    public String getCustomerName() {
        return customerName;
    }

    public Room getRoom() {
        return room;
    }

    @Override
    public String toString() {
        return "Customer: " + customerName +
               ", Room: " + room.getRoomNumber() +
               ", Category: " + room.getCategory();
    }
}

public class HotelReservationSystem {

    static ArrayList<Room> rooms = new ArrayList<>();
    static ArrayList<Booking> bookings = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        initializeRooms();

        int choice;

        do {
            System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
            System.out.println("1. View Available Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Reservation");
            System.out.println("4. View Bookings");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    showAvailableRooms();
                    break;

                case 2:
                    bookRoom();
                    break;

                case 3:
                    cancelReservation();
                    break;

                case 4:
                    viewBookings();
                    break;

                case 5:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 5);
    }

    static void initializeRooms() {
        rooms.add(new Room(101, "Standard"));
        rooms.add(new Room(102, "Standard"));
        rooms.add(new Room(201, "Deluxe"));
        rooms.add(new Room(202, "Deluxe"));
        rooms.add(new Room(301, "Suite"));
    }

    static void showAvailableRooms() {
        System.out.println("\nAvailable Rooms:");

        for (Room room : rooms) {
            if (room.isAvailable()) {
                System.out.println(room);
            }
        }
    }

    static void bookRoom() {

        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Room Category (Standard/Deluxe/Suite): ");
        String category = sc.nextLine();

        for (Room room : rooms) {

            if (room.isAvailable() &&
                room.getCategory().equalsIgnoreCase(category)) {

                System.out.println("Payment Processing...");
                System.out.println("Payment Successful!");

                room.setAvailable(false);

                Booking booking = new Booking(name, room);
                bookings.add(booking);

                saveBooking(booking);

                System.out.println("Booking Confirmed!");
                System.out.println(booking);

                return;
            }
        }

        System.out.println("No room available in selected category.");
    }

    static void cancelReservation() {

        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();

        Iterator<Booking> iterator = bookings.iterator();

        while (iterator.hasNext()) {

            Booking booking = iterator.next();

            if (booking.getCustomerName().equalsIgnoreCase(name)) {

                booking.getRoom().setAvailable(true);

                iterator.remove();

                System.out.println("Reservation Cancelled!");

                return;
            }
        }

        System.out.println("Booking not found.");
    }

    static void viewBookings() {

        if (bookings.isEmpty()) {
            System.out.println("No bookings found.");
            return;
        }

        System.out.println("\nBooking Details:");

        for (Booking booking : bookings) {
            System.out.println(booking);
        }
    }

    static void saveBooking(Booking booking) {

        try {
            FileWriter writer =
                    new FileWriter("bookings.txt", true);

            writer.write(
                    booking.getCustomerName() + "," +
                    booking.getRoom().getRoomNumber() + "," +
                    booking.getRoom().getCategory() + "\n"
            );

            writer.close();

        } catch (IOException e) {
            System.out.println("Error saving booking.");
        }
    }
}