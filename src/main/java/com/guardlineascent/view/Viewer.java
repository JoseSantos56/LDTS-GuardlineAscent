package com.guardlineascent.view;

import com.guardlineascent.gui.GUI;

import java.io.IOException;

public abstract class Viewer<T> {
    private final T model;

    public Viewer(T model) {
        this.model = model;
    }

    public void draw(GUI gui) throws IOException {
        gui.clear();
        drawModel(gui);
        gui.refresh();
    }

    public T getModel() {
        return model;
    }

    public abstract void drawModel(GUI gui);
}
