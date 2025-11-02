package momentopattern;

import java.util.Stack;

//CAreTaker: Manage momentos (snapshots of the texteditor state)
public class CareTaker {

    private final Stack<EditorMomento> history =  new Stack();

    public void saveState(TextEditor text){
        history.push(text.save());
    }

    public void undo(TextEditor text){
    if(!history.isEmpty()){
        history.pop();
        text.restore(history.peek());
    }
    }
}
