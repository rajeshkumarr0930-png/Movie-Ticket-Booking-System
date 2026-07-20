package model;

public class Seat {

    private int row;
    private int column;
    private boolean booked;

    // Constructor
    public Seat(int row, int column) {
        this.row = row;
        this.column = column;
        this.booked = false;
    }

    // Getters
    public int getRow() {
        return row;
    }

    public int getColumn() {
        return column;
    }

    public boolean isBooked() {
        return booked;
    }

    // Book the seat
    public void bookSeat() {
        booked = true;
    }

    // Cancel the booking
    public void cancelSeat() {
        booked = false;
    }
}