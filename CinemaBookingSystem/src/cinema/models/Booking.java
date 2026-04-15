package models;

import java.io.Serializable;
import java.util.List;

public class Booking implements Serializable {
    private static final long serialVersionUID = 1L;

    private String movieTitle;
    private String theatreName;
    private String theatreAddress;
    private String showTime;
    private List<String> seatNumbers;
    private boolean snacksOrderedToSeat;
    private String snacksDescription;
    private double snacksAmount;
    private String paymentType;
    private double totalAmount;

    public Booking(String movieTitle,
                   String theatreName,
                   String theatreAddress,
                   String showTime,
                   List<String> seatNumbers,
                   boolean snacksOrderedToSeat,
                   String snacksDescription,
                   double snacksAmount,
                   String paymentType,
                   double totalAmount) {
        this.movieTitle = movieTitle;
        this.theatreName = theatreName;
        this.theatreAddress = theatreAddress;
        this.showTime = showTime;
        this.seatNumbers = seatNumbers;
        this.snacksOrderedToSeat = snacksOrderedToSeat;
        this.snacksDescription = snacksDescription;
        this.snacksAmount = snacksAmount;
        this.paymentType = paymentType;
        this.totalAmount = totalAmount;
    }

    public String getMovieTitle() { return movieTitle; }
    public String getTheatreName() { return theatreName; }
    public String getTheatreAddress() { return theatreAddress; }
    public String getShowTime() { return showTime; }
    public List<String> getSeatNumbers() { return seatNumbers; }
    public boolean isSnacksOrderedToSeat() { return snacksOrderedToSeat; }
    public String getSnacksDescription() { return snacksDescription; }
    public double getSnacksAmount() { return snacksAmount; }
    public String getPaymentType() { return paymentType; }
    public double getTotalAmount() { return totalAmount; }
}



