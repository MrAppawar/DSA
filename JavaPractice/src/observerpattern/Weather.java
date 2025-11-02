package observerpattern;
import java.util.ArrayList;
import java.util.List;
public class Weather implements Subject{
    private float temp;

    private List<Observer> obList;

    public Weather(){
        obList = new ArrayList<>();
    }

    public void setTemp(float tempera){
        this.temp = tempera;
        notifyObservers();
    }
    @Override
    public void attach(Observer o) {
        obList.add(o);
    }

    @Override
    public void deAttach(Observer o) {
        obList.remove(o);
    }

    @Override
    public void notifyObservers() {
        for(Observer o:obList){
            o.update(temp);
        }
    }
}
