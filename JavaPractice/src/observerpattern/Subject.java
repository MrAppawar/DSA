package observerpattern;

public interface Subject {

    void attach(Observer o);

    void deAttach(Observer o);

    void notifyObservers();
}
