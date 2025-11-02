package observerpattern;

public class Client {
    public static void main(String[] args) {

        //publisher
        Weather w = new Weather();

        Laptop l = new Laptop();
        Mobile m = new Mobile();

        w.attach(l);
        w.attach(m);

        w.setTemp(24);
    }
}
