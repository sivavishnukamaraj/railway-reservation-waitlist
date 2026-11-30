import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class RailwayReservationSystem {

    static class Train {
        int number, totalSeats, availableSeats;
        String name, source, destination;

        Train(int number, String name, String source, String destination, int seats) {
            this.number = number; this.name = name;
            this.source = source; this.destination = destination;
            this.totalSeats = seats; this.availableSeats = seats;
        }
    }

    static class Booking {
        String bookingId, passengerName, source, destination, status;
        int age, trainNumber;
        static int nextId = 1001;

        Booking(String name, int age, int trainNumber, String source,
                String destination, String status) {
            this.bookingId = "RS" + nextId++;
            this.passengerName = name; this.age = age;
            this.trainNumber = trainNumber; this.source = source;
            this.destination = destination; this.status = status;
        }
    }

    static Scanner sc = new Scanner(System.in);
    static List<Train> trains = new ArrayList<>();
    static List<Booking> bookings = new ArrayList<>();

    public static void main(String[] args) {
        addSampleTrains();
        int choice;
        do {
            System.out.println("\n=== RAILWAY RESERVATION & WAITINGLIST SYSTEM ===");
            System.out.println("1. View trains");
            System.out.println("2. Book ticket");
            System.out.println("3. View all bookings");
            System.out.println("4. Search booking by ID");
            System.out.println("5. Exit");
            choice = readInt("Enter choice: ");
            switch (choice) {
                case 1: showTrains(); break;
                case 2: bookTicket(); break;
                case 3: showBookings(); break;
                case 4: searchBooking(); break;
                case 5: System.out.println("Thank you. Application closed."); break;
                default: System.out.println("Invalid choice. Select 1 to 5.");
            }
        } while (choice != 5);
        sc.close();
    }

    static void addSampleTrains() {
        trains.add(new Train(12601, "Chennai Express", "Mumbai", "Chennai", 2));
        trains.add(new Train(12951, "Mumbai Rajdhani", "Mumbai", "Delhi", 1));
        trains.add(new Train(12007, "Deccan Express", "Mumbai", "Pune", 3));
    }

    static void showTrains() {
        System.out.println("\nAvailable train list:");
        System.out.printf("%-8s %-20s %-12s %-12s %-10s%n",
                "Number", "Train", "From", "To", "Seats");
        for (Train t : trains) {
            System.out.printf("%-8d %-20s %-12s %-12s %-10d%n",
                    t.number, t.name, t.source, t.destination, t.availableSeats);
        }
    }

    static void bookTicket() {
        showTrains();
        int trainNo = readInt("Enter train number: ");
        Train selected = null;
        for (Train t : trains) {
            if (t.number == trainNo) { selected = t; break; }
        }
        if (selected == null) {
            System.out.println("Train number not found."); return;
        }
        System.out.print("Passenger name: ");
        String name = sc.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("Passenger name cannot be empty."); return;
        }
        int age = readInt("Passenger age: ");
        if (age < 1 || age > 120) {
            System.out.println("Enter a valid age between 1 and 120."); return;
        }
        String status;
        if (selected.availableSeats > 0) {
            selected.availableSeats--; status = "CONFIRMED";
        } else { status = "WAITING LIST"; }

        Booking b = new Booking(name, age, selected.number,
                selected.source, selected.destination, status);
        bookings.add(b);

        System.out.println("\n--- BOOKING RESULT ---");
        System.out.println("Booking ID : " + b.bookingId);
        System.out.println("Passenger  : " + b.passengerName);
        System.out.println("Train      : " + selected.name + " (" + selected.number + ")");
        System.out.println("Journey    : " + b.source + " to " + b.destination);
        System.out.println("Status     : " + b.status);
        if (status.equals("WAITING LIST"))
            System.out.println("Note       : No seats are currently available.");
    }

    static void showBookings() {
        if (bookings.isEmpty()) {
            System.out.println("No bookings have been recorded."); return;
        }
        System.out.println("\nBooking records:");
        for (Booking b : bookings) {
            System.out.println(b.bookingId + " | " + b.passengerName
                    + " | Train " + b.trainNumber + " | "
                    + b.source + " to " + b.destination + " | " + b.status);
        }
    }

    static void searchBooking() {
        System.out.print("Enter booking ID (example RS1001): ");
        String id = sc.nextLine().trim();
        for (Booking b : bookings) {
            if (b.bookingId.equalsIgnoreCase(id)) {
                System.out.println("Booking ID : " + b.bookingId);
                System.out.println("Passenger  : " + b.passengerName);
                System.out.println("Age        : " + b.age);
                System.out.println("Train No.  : " + b.trainNumber);
                System.out.println("Journey    : " + b.source + " to " + b.destination);
                System.out.println("Status     : " + b.status); return;
            }
        }
        System.out.println("No booking found with ID " + id + ".");
    }

    static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = sc.nextLine().trim();
            try { return Integer.parseInt(value); }
            catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }
}
