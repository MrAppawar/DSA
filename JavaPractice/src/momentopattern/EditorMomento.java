package momentopattern;
//it will store internl state on Editor text class
public class EditorMomento {

    private final String content;

    public EditorMomento(String content){
        this.content = content;
    }

    public String getContent(){
        return this.content;
    }
}
