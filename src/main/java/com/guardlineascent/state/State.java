package com.guardlineascent.state;

import com.guardlineascent.Game;
import com.guardlineascent.controller.Controller;
import com.guardlineascent.gui.GUI;
import com.guardlineascent.view.Viewer;

import java.io.IOException;

public abstract class State<T> {
    private final T model;
    private final Viewer<T> viewer;
    private final Controller<T> controller;

    public State() {
        model = getSubClassModel();
        viewer = getSubClassViewer();
        controller = getSubClassController();
    }

    public T getModel() {
        return model;
    }

    protected abstract T getSubClassModel();

    protected abstract Viewer<T> getSubClassViewer();

    protected abstract Controller<T> getSubClassController();

    public void step(Game game, GUI gui) throws IOException {
        GUI.ACTION action = gui.getAction();
        controller.step(game, action);
        viewer.draw(gui);
    }
}