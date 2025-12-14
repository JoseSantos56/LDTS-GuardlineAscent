package com.guardlineascent;

import com.guardlineascent.gui.GUI;
import com.guardlineascent.gui.LanternaGUI;
import com.guardlineascent.state.HomeState;
import com.guardlineascent.state.State;

import java.awt.*;
import java.io.IOException;
import java.net.URISyntaxException;

public class Game {
    private final GUI gui;
    private State state;

    public Game() throws IOException, FontFormatException, URISyntaxException {
        this.gui = new LanternaGUI(64, 32);
        this.state = new HomeState();
    }

    public void setState(State state) {
        this.state = state;
    }

    public void start() throws InterruptedException, IOException {
        int FPS = 12;
        int frameTime = 1000 / FPS;

        while (state != null) {
            long startTime = System.currentTimeMillis();

            state.step(this, gui);

            long elapsedTime = System.currentTimeMillis() - startTime;
            long sleepTime = frameTime - elapsedTime;

            if (sleepTime > 0) Thread.sleep(sleepTime);
        }
        gui.close();
    }
}
