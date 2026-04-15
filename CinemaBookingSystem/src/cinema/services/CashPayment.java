package services;

public class CashPayment implements Payment {
    
    public void pay(double amount) {
        System.out.println(" Paid Rs." + amount + " in Cash.");
    }
}