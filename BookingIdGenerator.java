package util;

public class BookingIdGenerator {

    private static int counter = 1001;

    private BookingIdGenerator() {
        // Prevent object creation
    }

    public static String generateBookingId() {
        return "B" + counter++;
    }
}