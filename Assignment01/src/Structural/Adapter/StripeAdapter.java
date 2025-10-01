package Structural.Adapter;

public class StripeAdapter implements PaymentProcessor {
    private StripePayment stripePayment;

    public StripeAdapter(StripePayment stripePayment) {
        this.stripePayment = stripePayment;
    }

    @Override
    public void pay(double amount) {
        // Translate pay() call to makePayment()
        stripePayment.makePayment(amount);
    }
}

