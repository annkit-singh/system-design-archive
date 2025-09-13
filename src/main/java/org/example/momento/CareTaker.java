package org.example.momento;

import java.util.Stack;

public class CareTaker {
    Stack<EditorMomento> myStack = new Stack<>();

    public void saveState(TextEditor editor) {
        myStack.push(editor.save());
    }

    public void undo(TextEditor editor) {
        if(!myStack.isEmpty()) {
            myStack.pop();
            editor.restore(myStack.peek());
        }
    }
}
