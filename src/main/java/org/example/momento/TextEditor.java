package org.example.momento;

public class TextEditor {
    String content="";
    Integer cursor=0;
    String style="Plain";

    public void type(String content) {
        this.content += content;
        this.cursor = this.content.length();
    }

    public Integer getCursor() {
        return this.cursor;
    }
    public void changeStyle(String style) {
         this.style=style;
    }

    public String getContent() {
        return this.content;
    }

    public EditorMomento save() { //equivalent to createMomento
        return new EditorMomento(content,cursor,style);
    }

    public void restore(EditorMomento momento) {
        content= momento.getState();
        cursor=momento.getCursor();
        style=momento.getStyle();
    }

    @Override
    public String toString() {
        return "TextEditor{" +
                "content='" + content + '\'' +
                ", cursor=" + cursor +
                ", style='" + style + '\'' +
                '}';
    }
}
