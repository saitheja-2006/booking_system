package services;

public class UPIPayment implements Payment {
    public void pay(double amount) {
        System.out.println(" Paid Rs." + amount + " via UPI.");
    }
}