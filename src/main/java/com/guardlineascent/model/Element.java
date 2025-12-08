package com.guardlineascent.model;

import com.guardlineascent.ui.GenericGUI;

public abstract class Element {
    protected String color;
    protected Position position;
    protected String figure;

    public Element(String color, Position position, String figure) {
        this.color = color;
        this.position = position;
        this.figure = figure;
    }

    public Position getPosition() {
        return position;
    }

    public String getColor() {
        return color;
    }

    public String getFigure() {
        return figure;
    }

    public abstract void draw(GenericGUI gui);
}