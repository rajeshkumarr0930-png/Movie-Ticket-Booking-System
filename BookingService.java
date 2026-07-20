package service;

import java.util.HashMap;

import exception.SeatAlreadyBookedException;
import model.Booking;
import model.Movie;
import model.Seat;
import model.Theatre;
import util.BookingIdGenerator;

public class BookingService {

    private Theatre theatre;
    private Movie movie;

    // Stores all bookings using Booking ID
    private HashMap<String, Booking> bookings;

    public BookingService(Theatre theatre, Movie movie) {
        this.theatre = theatre;
        this.movie = movie;
        this.bookings = new HashMap<>();
    }

    // Display seating arrangement
    public void displaySeats() {
        theatre.displaySeats();
    }

    // Book a seat
    public void bookSeat(String customerName, int row, int col) {

        Seat seat = theatre.getSeat(row, col);

        if (seat == null) {
            System.out.println("Invalid seat selection!");
            return;
        }

        try {

            if (seat.isBooked()) {
                throw new SeatAlreadyBookedException();
            }

            seat.bookSeat();

            String bookingId = BookingIdGenerator.generateBookingId();

            Booking booking = new Booking(
                    bookingId,
                    customerName,
                    seat,
                    movie);

            bookings.put(bookingId, booking);

            System.out.println("\nBooking Successful!");
            System.out.println("----------------------");
            System.out.println("Booking ID : " + bookingId);
            System.out.println("Customer   : " + customerName);
            System.out.println("Movie      : " + movie.getMovieName());
            System.out.println("Seat       : Row " + (row + 1)
                    + " Column " + (col + 1));

        } catch (SeatAlreadyBookedException e) {
            System.out.println(e.getMessage());
        }
    }

    // Cancel booking
    public void cancelBooking(String bookingId) {

        if (!bookings.containsKey(bookingId)) {
            System.out.println("Booking ID not found!");
            return;
        }

        Booking booking = bookings.get(bookingId);

        booking.getSeat().cancelSeat();

        bookings.remove(bookingId);

        System.out.println("Booking cancelled successfully.");
    }

    // View all bookings
    public void displayBookings() {

        if (bookings.isEmpty()) {
            System.out.println("No bookings available.");
            return;
        }

        System.out.println("\n======= BOOKINGS =======");

        for (Booking booking : bookings.values()) {

            System.out.println("----------------------------");
            System.out.println("Booking ID : " + booking.getBookingId());
            System.out.println("Customer   : " + booking.getCustomerName());
            System.out.println("Movie      : " + booking.getMovie().getMovieName());
            System.out.println("Seat       : Row "
                    + (booking.getSeat().getRow() + 1)
                    + " Column "
                    + (booking.getSeat().getColumn() + 1));
        }
    }
}