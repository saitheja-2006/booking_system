package models;

import exceptions.*;

public class Show {
    private String time;
    private boolean[][] seats;

    public Show(String time, int rows, int cols) {
        this.time = time;
        seats = new boolean[rows][cols];
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++)
                seats[i][j] = true;
    }

    public String getTime() { return time; }

    public void displaySeats() {
        System.out.print("   ");
        for (int j = 0; j < seats[0].length; j++) System.out.print((j+1) + " ");
        System.out.println();

        for (int i = 0; i < seats.length; i++) {
            char rowLetter = (char) ('A' + i);
            System.out.print(rowLetter + "  ");
            for (int j = 0; j < seats[i].length; j++)
                System.out.print(seats[i][j] ? "O " : "X ");
            System.out.println();
        }
        System.out.println();
    }

    public int getAvailableSeats() {
        int count = 0;
        for (boolean[] row : seats)
            for (boolean seat : row)
                if (seat) count++;
        return count;
    }

    public void bookSeat(String rowLetter, int col) throws SeatNotAvailableException {
        int row = rowLetter.toUpperCase().charAt(0) - 'A';
        col = col - 1;
        if (row < 0 || row >= seats.length || col < 0 || col >= seats[0].length)
            throw new SeatNotAvailableException("Invalid seat " + rowLetter + (col+1));
        if (!seats[row][col])
            throw new SeatNotAvailableException("Seat already booked: " + rowLetter + (col+1));
        seats[row][col] = false;
    }
}