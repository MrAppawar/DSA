package templatemethodpattern;

public class Client {
    public static void main(String[] args) {
        CsvParser c = new CsvParser();
        JsonParser j = new JsonParser();
        c.parse();
        j.parse();
    }
}
