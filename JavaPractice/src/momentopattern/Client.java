package momentopattern;

public class Client {


    public static void main(String[] args) {

        TextEditor te = new TextEditor();
        CareTaker ct = new CareTaker();//history

        te.write("Hello World");
        ct.saveState(te);

        te.write("Hello Everyone");
        ct.saveState(te);
        ct.undo(te);
        System.out.println(te.getContent());
    }
}
