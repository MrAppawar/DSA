package strategypattern;

public class DebitCard implements PaymentStrategy{
    @Override
    public void processPayMent() {
        System.out.println("payment via Debit Card");
    }
}
