package templatemethodpattern;

public abstract class DataParser {

    //template method() define the step of the algorithum
    public final void parse(){
        openFile();;
        parseData();
        closeFile();;
    }

    abstract void parseData() ;

    //common logic to avoid duplication
    protected void openFile(){
        System.out.println("Open File");
    }

    //common logic to avoid duplication
    protected void closeFile(){
        System.out.println("Close File");
    }
}
