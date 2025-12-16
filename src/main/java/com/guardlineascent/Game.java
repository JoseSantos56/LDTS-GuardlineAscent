package com.guardlineascent;

import com.guardlineascent.gui.GUI;
import com.guardlineascent.gui.LanternaGUI;
import com.guardlineascent.model.Menu;
import com.guardlineascent.model.Settings;
import com.guardlineascent.state.HomeState;
import com.guardlineascent.state.SettingsState;
import com.guardlineascent.state.State;

import java.awt.*;
import java.io.IOException;
import java.net.URISyntaxException;

public class Game {
    private final GUI gui;

    // storing of persistent states (personalizable)
    private final HomeState homeState;
    private final SettingsState settingsState;
    private final Settings settings;
    private final Menu menu;

    private State currentState;

    public Game() throws IOException, FontFormatException, URISyntaxException {
        gui = new LanternaGUI(67, 34);

        menu = new Menu();
        settings = new Settings();

        homeState = new HomeState(menu);
        settingsState = new SettingsState(settings, menu);

        currentState = homeState;
    }

    public void setState(State state) {
        this.currentState = state;
    }

    public void setHomeState() {
        currentState = homeState;
    }

    public void setSettingsState() {
        currentState = settingsState;
    }

    public void start() throws InterruptedException, IOException {
        int FPS = 20;
        int frameTime = 1000 / FPS;

        while (currentState != null) {
            long startTime = System.currentTimeMillis();

            currentState.step(this, gui, startTime);

            long elapsedTime = System.currentTimeMillis() - startTime;
            long sleepTime = frameTime - elapsedTime;

            if (sleepTime > 0) Thread.sleep(sleepTime);
        }
        gui.close();
    }
}
