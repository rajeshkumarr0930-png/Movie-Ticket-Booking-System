package model;

public class Theatre {

    private Seat[][] seats;
    private int rows;
    private int cols;

    // Constructor
    public Theatre(int rows, int cols) {

        this.rows = rows;
        this.cols = cols;

        seats = new Seat[rows][cols];

        // Initialize every seat
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                seats[i][j] = new Seat(i, j);
            }
        }
    }

    // Return a particular seat
    public Seat getSeat(int row, int col) {

        if (row < 0 || row >= rows || col < 0 || col >= cols) {
            return null;
        }

        return seats[row][col];
    }

    // Display theatre seating
    public void displaySeats() {

        System.out.println("\n========= THEATRE SEATING =========");

        System.out.print("     ");

        for (int i = 0; i < cols; i++) {
            System.out.printf("C%-3d", i + 1);
        }

        System.out.println();

        for (int i = 0; i < rows; i++) {

            System.out.printf("R%-3d", i + 1);

            for (int j = 0; j < cols; j++) {

                if (seats[i][j].isBooked()) {
                    System.out.print(" X  ");
                } else {
                    System.out.print(" O  ");
                }

            }

            System.out.println();
        }

        System.out.println();
        System.out.println("O = Available");
        System.out.println("X = Booked");
    }

}