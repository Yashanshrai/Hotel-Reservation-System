import java.sql.Connection;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Connection connection = DatabaseConnection.getConnection();
             Scanner scanner = new Scanner(System.in)) {

            ReservationService service = new ReservationService();

            while (true) {
                System.out.println("\n=== HOTEL MANAGEMENT SYSTEM ===");
                System.out.println("1. Reserve a room");
                System.out.println("2. View Reservations");
                System.out.println("3. Get Room Number");
                System.out.println("4. Update Reservation");
                System.out.println("5. Delete Reservation");
                System.out.println("0. Exit");
                System.out.print("Choose an option: ");

                int choice = scanner.nextInt();

                switch (choice) {
                    case 1 -> service.reserveRoom(connection, scanner);
                    case 2 -> service.viewReservations(connection);
                    case 3 -> service.getRoomNumber(connection, scanner);
                    case 4 -> service.updateReservation(connection, scanner);
                    case 5 -> service.deleteReservation(connection, scanner);
                    case 0 -> {
                        System.out.println("Thank you for using Hotel Reservation System!");
                        return;
                    }
                    default -> System.out.println("Invalid choice, please try again.");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
