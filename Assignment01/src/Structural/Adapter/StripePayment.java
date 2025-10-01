package Structural.Adapter;

public class StripePayment {
    public void makePayment(double amountInUSD) {
        System.out.println("Paid $" + amountInUSD + " using Stripe");
    }
}