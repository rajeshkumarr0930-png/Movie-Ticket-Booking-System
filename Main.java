import java.util.Scanner;

import model.Movie;
import model.Theatre;
import service.BookingService;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Create Movie
        Movie movie = new Movie(
                "M101",
                "Interstellar",
                "English",
                169);

        // Create Theatre (5 Rows × 5 Columns)
        Theatre theatre = new Theatre(5, 5);

        // Create Booking Service
        BookingService bookingService = new BookingService(theatre, movie);

        while (true) {

            System.out.println("\n======================================");
            System.out.println("      MOVIE TICKET BOOKING SYSTEM");
            System.out.println("======================================");
            System.out.println("1. Display Seats");
            System.out.println("2. Book Seat");
            System.out.println("3. Cancel Booking");
            System.out.println("4. View Bookings");
            System.out.println("5. Exit");
            System.out.print("\nEnter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    bookingService.displaySeats();
                    break;

                case 2:

                    sc.nextLine();

                    System.out.print("Enter Customer Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Row (1-5): ");
                    int row = sc.nextInt() - 1;

                    System.out.print("Enter Column (1-5): ");
                    int col = sc.nextInt() - 1;

                    bookingService.bookSeat(name, row, col);
                    break;

                case 3:

                    sc.nextLine();

                    System.out.print("Enter Booking ID: ");
                    String bookingId = sc.nextLine();

                    bookingService.cancelBooking(bookingId);
                    break;

                case 4:

                    bookingService.displayBookings();
                    break;

                case 5:

                    System.out.println("\nThank You!");
                    sc.close();
                    System.exit(0);

                default:

                    System.out.println("Invalid Choice!");
            }
        }
    }
}