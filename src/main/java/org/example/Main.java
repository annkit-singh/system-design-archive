package org.example;

import org.example.momento.CareTaker;
import org.example.momento.TextEditor;

public class Main {
    public static void main(String[] args) {
        TextEditor editor = new TextEditor();
        CareTaker careTaker = new CareTaker();
        editor.type("Hello ");
        editor.changeStyle("Bold");
        careTaker.saveState(editor);

        editor.type("World");
        editor.changeStyle("Underlined");
        careTaker.saveState(editor);

        editor.type("Aankit");
        editor.changeStyle("Plain Bold");
        careTaker.saveState(editor);

        System.out.println(editor);


    }
}