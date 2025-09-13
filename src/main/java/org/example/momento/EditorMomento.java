package org.example.momento;

public class EditorMomento {
    final private String state;
    final private Integer cursor;
    final private String style;

    public EditorMomento(String state, Integer cursor, String style) {
        this.state = state;
        this.cursor = cursor;
        this.style = style;
    }
    public String getState(){
        return this.state;
    }

    public Integer getCursor() {
        return cursor;
    }

    public String getStyle() {
        return style;
    }
}
