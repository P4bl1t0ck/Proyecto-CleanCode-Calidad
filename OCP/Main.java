/*OCP principle */

interface PaymentMethod {
    void process(double amount);
}

class CreditCardPayment implements PaymentMethod {

    public void process(double amount) {
        System.out.println(
            "Processing Credit Card payment of $" + amount
        );
    }
}

class PayPalPayment implements PaymentMethod {

    public void process(double amount) {
        System.out.println(
            "Processing PayPal payment of $" + amount
        );
    }
}

class CashPayment implements PaymentMethod {

    public void process(double amount) {
        System.out.println(
            "Processing Cash payment of $" + amount
        );
    }
}

class PaymentProcessor {

    public void processPayment(
            PaymentMethod paymentMethod, double amount) {

        paymentMethod.process(amount);
    }
}

public class Main {

    public static void main(String[] args) {

        PaymentProcessor processor = new PaymentProcessor();

        processor.processPayment(
            new CreditCardPayment(), 100.0
        );

        processor.processPayment(
            new PayPalPayment(), 100.0
        );

        processor.processPayment(
            new CashPayment(), 100.0
        );

        processor.processPayment(new CryptoPayment(), 100.0);
    }
}