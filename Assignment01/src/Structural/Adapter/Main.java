package Structural.Adapter;

public class Main {
    public static void main(String[] args) {
        PaymentProcessor paypal = new PayPalPayment();
        paypal.pay(100);

        StripePayment stripe = new StripePayment();
        PaymentProcessor stripeAdapter = new StripeAdapter(stripe);
        stripeAdapter.pay(200);
    }
}
