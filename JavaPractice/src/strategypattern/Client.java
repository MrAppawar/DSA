package strategypattern;

public class Client {

    public static void main(String[] args) {

        PaymentService s = new PaymentService();
        s.setStrategy(new CreditCard());
        s.pay();
        System.out.println(10 ^ 3);
        System.out.println(10 | 3);
        System.out.println(10 & 3);


    }
}
