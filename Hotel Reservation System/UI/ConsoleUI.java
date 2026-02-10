package Hotel.UI;

import Hotel.Model.*;
import Hotel.Service.BookingManager;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class ConsoleUI {

    private final BookingManager manager;
    private final Scanner sc = new Scanner(System.in);

    public ConsoleUI(BookingManager manager) {
        this.manager = manager;
    }

    public void run() {
        while (true) {
            System.out.println("\n=== HOTEL BOOKING SYSTEM ===");
            System.out.println("1. Search Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Reservation");
            System.out.println("4. View Bookings");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1 -> searchUI();
                case 2 -> bookUI();
                case 3 -> cancelUI();
                case 4 -> viewUI();
                case 5 -> { System.out.println("Goodbye!"); return; }
            }
        }
    }

    private void searchUI() {
        System.out.print("Category (1-Standard, 2-Deluxe, 3-Suite): ");
        int c = sc.nextInt(); sc.nextLine();
        Category cat = Category.values()[c-1];

        System.out.print("Check-in (yyyy-mm-dd): ");
        LocalDate from = LocalDate.parse(sc.nextLine());

        System.out.print("Check-out (yyyy-mm-dd): ");
        LocalDate to = LocalDate.parse(sc.nextLine());

        List<Room> result = manager.search(cat, from, to);

        if (result.isEmpty())
            System.out.println("No rooms available.");
        else
            result.forEach(System.out::println);
    }

    private void bookUI() {
        System.out.print("Room ID: ");
        int roomId = sc.nextInt(); sc.nextLine();

        System.out.print("Your name: ");
        String name = sc.nextLine();

        System.out.print("Contact: ");
        String contact = sc.nextLine();

        System.out.print("Check-in: ");
        LocalDate from = LocalDate.parse(sc.nextLine());

        System.out.print("Check-out: ");
        LocalDate to = LocalDate.parse(sc.nextLine());

        Customer c = new Customer(name, contact);
        Reservation r = manager.bookRoom(roomId, c, from, to);

        if (r == null)
            System.out.println("Invalid Room");
        else
            System.out.println("Booked Successfully: " + r);
    }

    private void cancelUI() {
        System.out.print("Reservation ID: ");
        int id = sc.nextInt();

        if (manager.cancel(id))
            System.out.println("Reservation cancelled.");
        else
            System.out.println("Not found!");
    }

    private void viewUI() {
        manager.getAllReservations().forEach(System.out::println);
    }
}
