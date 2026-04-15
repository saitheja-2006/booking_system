package main;

import java.util.Scanner;
import models.*;
import services.*;

public class CinemaBookingApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Movie movie1 = new Movie("Avengers: Endgame");
        Movie movie2 = new Movie("Inception");
        Movie movie3 = new Movie("Titanic");
        Movie movie4 = new Movie("The Dark Knight");
        Movie[] movies = { movie1, movie2, movie3, movie4 };

        Theatre theatre1 = new Theatre("PVR Cinemas", "MG Road, Bengaluru", new Show[]{
            new Show("10:00 AM", 6, 10),
            new Show("1:00 PM", 5, 9),
            new Show("6:00 PM", 7, 10)
        });
        Theatre theatre2 = new Theatre("INOX", "Phoenix Mall, Mumbai", new Show[]{
            new Show("11:00 AM", 6, 10),
            new Show("2:00 PM", 7, 11),
            new Show("7:00 PM", 5, 9)
        });
        Theatre theatre3 = new Theatre("Cinepolis", "City Center, Delhi", new Show[]{
            new Show("9:30 AM", 9, 10),
            new Show("12:30 PM", 5, 10),
            new Show("5:30 PM", 8, 9)
        });
        Theatre theatre4 = new Theatre("Fun Cinemas", "Central Mall, Chennai", new Show[]{
            new Show("10:30 AM", 6, 10),
            new Show("1:30 PM", 7, 9),
            new Show("6:30 PM", 9, 10)
        });

        Theatre[][] theatres = {
            { theatre1, theatre2 },
            { theatre2, theatre3 },
            { theatre1, theatre3, theatre4 },
            { theatre1, theatre4 }
        };

        BookingService bookingService = new BookingService();
        boolean continueBooking = true;

        System.out.println("=== Welcome to Cinema Booking System ===");

        while (continueBooking) {
            System.out.println("\nSelect a Movie:");
            for (int i = 0; i < movies.length; i++)
                System.out.println((i+1) + ". " + movies[i].getTitle());
            System.out.print("Enter movie Choice:");
            int movieChoice = sc.nextInt();
            Movie selectedMovie = movies[movieChoice - 1];

            Theatre[] availableTheatres = theatres[movieChoice - 1];
            System.out.println("\nSelect a Theatre for " + selectedMovie.getTitle() + ":");
            for (int i = 0; i < availableTheatres.length; i++) {
                System.out.println((i+1) + ". " + availableTheatres[i].getName() +
                        " (" + availableTheatres[i].getAddress() + ")");
            }
            System.out.print("Enter Theatre Choice:");
            int theatreChoice = sc.nextInt();
            Theatre selectedTheatre = availableTheatres[theatreChoice - 1];

            Show[] shows = selectedTheatre.getShows();
            System.out.println("\nAvailable Showtimes:");
            for (int i = 0; i < shows.length; i++)
                System.out.println((i+1) + ". " + shows[i].getTime());
            System.out.print("Enter ShowTime :");
            int showChoice = sc.nextInt();
            Show selectedShow = shows[showChoice - 1];

            System.out.print("\nEnter number of seats to book: ");
            int tickets = sc.nextInt();

            System.out.println("\nChoose Payment Method: 1. Cash  2. UPI");
            int payChoice = sc.nextInt();
            Payment payment = (payChoice == 1) ? new CashPayment() : new UPIPayment();

            bookingService.bookSeatsInteractive(selectedMovie, selectedTheatre, selectedShow, tickets, payment, sc);

            System.out.println("\nDo you want to book another movie/show? (Y/N)");
            char cont = sc.next().toUpperCase().charAt(0);
            continueBooking = (cont == 'Y');
        }

        System.out.println("\n Thank you for using Cinema Booking System!");
        sc.close();
    }
}