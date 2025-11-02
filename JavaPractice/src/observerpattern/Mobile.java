package observerpattern;

public class Mobile implements Observer {


    @Override
    public void update(float temp) {
        System.out.println("Temp on mobile is : " + temp);
    }
}
