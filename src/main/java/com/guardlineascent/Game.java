package com.guardlineascent;

import com.guardlineascent.gui.GUI;
import com.guardlineascent.gui.LanternaGUI;
import com.guardlineascent.model.Battlefield;
import com.guardlineascent.model.Menu;
import com.guardlineascent.state.HomeState;
import com.guardlineascent.state.PlayState;
import com.guardlineascent.state.SettingsState;
import com.guardlineascent.state.State;

import java.awt.*;
import java.io.IOException;
import java.net.URISyntaxException;

public class Game {
    private final GUI gui;
    private final HomeState homeState;
    private final PlayState playState;
    private final SettingsState settingsState;
    private State currentState;

    public Game() throws IOException, FontFormatException, URISyntaxException {
        gui = new LanternaGUI(64, 32);
        homeState = new HomeState();
        playState = new PlayState();
        settingsState = new SettingsState(homeState.getModel(), playState.getModel());
        currentState = homeState;
    }

    public void setState(State state) {
        this.currentState = state;
    }

    public void setHomeState() {
        currentState = homeState;
    }

    public void setPlayState() {
        currentState = playState;
    }

    public void setSettingsState() {
        currentState = settingsState;
    }

    public void start() throws InterruptedException, IOException {
        int FPS = 12;
        int frameTime = 1000 / FPS;

        while (currentState != null) {
            long startTime = System.currentTimeMillis();

            currentState.step(this, gui);

            long elapsedTime = System.currentTimeMillis() - startTime;
            long sleepTime = frameTime - elapsedTime;

            if (sleepTime > 0) Thread.sleep(sleepTime);
        }
        gui.close();
    }
}
