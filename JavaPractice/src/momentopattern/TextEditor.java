package momentopattern;

public class TextEditor {

    private String content;

    public void write(String cont){
        this.content = cont;
    }

    public String getContent(){
        return this.content;
    }

    //save the current stated of text editor
    public EditorMomento save(){
        return new EditorMomento(content);
    }

    //restore (momento -> update the state of current content)
    public void restore(EditorMomento em){
        content = em.getContent();
    }

}
