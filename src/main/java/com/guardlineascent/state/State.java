package com.guardlineascent.state;

import com.googlecode.lanterna.input.KeyStroke;
import com.guardlineascent.Game;
import com.guardlineascent.controller.Controller;
import com.guardlineascent.gui.GUI;
import com.guardlineascent.model.ColorSelection;
import com.guardlineascent.view.Viewer;

import java.io.IOException;

public abstract class State<T> {
    private final T model;
    private final Viewer<T> viewer;
    private final Controller<T> controller;

    public State(T model, Viewer<T> viewer, Controller<T> controller) {
        this.model = model;
        this.viewer = viewer;
        this.controller = controller;
    }

    public T getModel() {
        return model;
    }

    public void step(Game game, GUI gui, long time) throws IOException {
        int screenHeight = gui.getHeight();
        if (model instanceof ColorSelection) {
            GUI.Input input = gui.getActionAndChar();
            controller.step(game, input.action(), input.c(), time, screenHeight);
        } else {
            GUI.ACTION action = gui.getAction();
            controller.step(game, action, null, time, screenHeight);
        }
        viewer.draw(gui);
    }
}