package services;

import exceptions.SeatNotAvailableException;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;
import models.*;

public class BookingService {

    public void bookSeatsInteractive(Movie movie, Theatre theatre, Show show, int tickets, Payment payment, Scanner sc) {
        try {
            if (tickets > show.getAvailableSeats()) {
                System.out.println("Not enough seats available!");
                return;
            }

            show.displaySeats();
            System.out.println("Enter seats (e.g., A1 B3 C4):");
            sc.nextLine();
            String input = sc.nextLine();
            String[] seatInputs = input.split(" ");

            if (seatInputs.length != tickets) {
                System.out.println("Number of seats entered does not match ticket count.");
                return;
            }

            for (String seat : seatInputs) {
                char rowLetter = seat.charAt(0);
                int col = Integer.parseInt(seat.substring(1));
                show.bookSeat(String.valueOf(rowLetter), col);
            }

            System.out.println("Seats booked successfully: " + String.join(", ", seatInputs));

           
            boolean snacksOrdered = false;
            StringBuilder snacksDescBuilder = new StringBuilder();
            double snacksAmount = 0.0;

            System.out.println("\nDo you want to order snacks to your seat? (Y/N)");
            char snackChoice = sc.next().toUpperCase().charAt(0);
            if (snackChoice == 'Y') {
                snacksOrdered = true;
                boolean addMore = true;
                while (addMore) {
                    System.out.println("\nSnack Menu:");
                    System.out.println("1. Popcorn (Rs.120)");
                    System.out.println("2. Coke (Rs.80)");
                    System.out.println("3. Nachos (Rs.150)");
                    System.out.println("4. Combo (Popcorn + Coke) (Rs.180)");
                    System.out.println("0. Done");
                    System.out.print("Enter choice: ");

                    
                    if (!sc.hasNextInt()) {
                        String invalid = sc.next(); // consume invalid token
                        System.out.println("Exception: invalid snack choice \"" + invalid + "\". Cancelling this booking.");
                        return;
                    }

                    int choice = sc.nextInt();
                    switch (choice) {
                        case 1:
                            snacksDescBuilder.append("Popcorn, ");
                            snacksAmount += 120;
                            break;
                        case 2:
                            snacksDescBuilder.append("Coke, ");
                            snacksAmount += 80;
                            break;
                        case 3:
                            snacksDescBuilder.append("Nachos, ");
                            snacksAmount += 150;
                            break;
                        case 4:
                            snacksDescBuilder.append("Combo(Popcorn+Coke), ");
                            snacksAmount += 180;
                            break;
                        case 0:
                            addMore = false;
                            break;
                        default:
                            System.out.println("Invalid choice. Try again.");
                    }
                }
            }

            String snacksDescription = snacksDescBuilder.toString();
            if (snacksDescription.endsWith(", ")) {
                snacksDescription = snacksDescription.substring(0, snacksDescription.length() - 2);
            }

            double baseAmount = tickets * 200;
            double totalAmount = baseAmount + snacksAmount;

            System.out.println("Base Ticket Amount: Rs." + baseAmount);
            if (snacksOrdered) {
                System.out.println("Snacks Amount: Rs." + snacksAmount + " (" + snacksDescription + ")");
            }
            System.out.println("Total Amount to Pay: Rs." + totalAmount);

            payment.pay(totalAmount);

            String paymentType = (payment instanceof CashPayment) ? "Cash" : "UPI";

       
            Booking booking = new Booking(
                    movie.getTitle(),
                    theatre.getName(),
                    theatre.getAddress(),
                    show.getTime(),
                    new ArrayList<>(Arrays.asList(seatInputs)),
                    snacksOrdered,
                    snacksDescription,
                    snacksAmount,
                    paymentType,
                    totalAmount
            );

            writeBookingSerializable(booking);

            show.displaySeats();

        } catch (SeatNotAvailableException e) {
            System.out.println("" + e.getMessage());
        } catch (Exception e) {
            System.out.println("Booking failed: " + e.getMessage());
        }
    }

    private void writeBookingSerializable(Booking booking) {
        File file = new File("bookings.ser");
        boolean append = file.exists();

        try (FileOutputStream fos = new FileOutputStream(file, true);
             ObjectOutputStream oos = append
                     ? new AppendableObjectOutputStream(fos)
                     : new ObjectOutputStream(fos)) {
            oos.writeObject(booking);
        } catch (IOException e) {
            System.out.println("Failed to serialize booking: " + e.getMessage());
        }
    }

    
    private static class AppendableObjectOutputStream extends ObjectOutputStream {
        AppendableObjectOutputStream(FileOutputStream fos) throws IOException {
            super(fos);
        }

       
        protected void writeStreamHeader() throws IOException {
           
            reset();
        }
    }
}