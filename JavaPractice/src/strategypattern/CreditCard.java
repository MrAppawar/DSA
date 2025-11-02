package strategypattern;

public class CreditCard implements PaymentStrategy{

    @Override
    public void processPayMent() {
        System.out.println("Payment via Credit card");
    }
}
