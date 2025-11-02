package strategypattern;

public class PaymentService {

    private PaymentStrategy strategy;

    public void setStrategy(PaymentStrategy strategy){
        this.strategy = strategy;
    }

    public void pay(){
        this.strategy.processPayMent();
    }
}
