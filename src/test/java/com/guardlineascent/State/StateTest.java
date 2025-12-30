package com.guardlineascent.State;

import com.guardlineascent.Game;
import com.guardlineascent.controller.Controller;
import com.guardlineascent.controller.SettingsController;
import com.guardlineascent.gui.GUI;
import com.guardlineascent.model.ColorSelection;
import com.guardlineascent.model.Settings;
import com.guardlineascent.state.State;
import com.guardlineascent.view.SettingsViewer;
import com.guardlineascent.view.Viewer;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.awt.*;
import java.io.IOException;

import static org.mockito.Mockito.*;

public class StateTest {

    @SuppressWarnings("unchecked")
    private static class StringTestState extends State<String>{
        StringTestState(String model) {
            super(model);
        }

        @Override
        protected Viewer<String> createViewer() {
            return mock(Viewer.class);
        }

        @Override
        protected Controller<String> createController() {
            return mock(Controller.class);
        }
    }

    @SuppressWarnings("unchecked")
    private static class ColorTestState extends State<ColorSelection>{
        ColorTestState(ColorSelection model){
            super(model);
        }

        @Override
        protected Viewer<ColorSelection> createViewer() {
            return mock(Viewer.class);
        }

        @Override
        protected Controller<ColorSelection> createController() {
            return mock(Controller.class);
        }
    }

    private State state;
    private Game game;
    private GUI gui;

    @BeforeEach
    void setUp(){
        game = mock(Game.class);
        gui = mock(GUI.class);

    }

    @Test
    public void getModel(){
        String model = "Teste";
        state = new StringTestState(model);
        Assertions.assertEquals(model,state.getModel());
    }

    @Test
    public void step() throws IOException {
        String model = "Teste";
        state = new StringTestState(model);

        when(gui.getHeight()).thenReturn(10);
        when(gui.getAction()).thenReturn(GUI.ACTION.ARROW_UP);

        state.step(game,gui,1000);

        verify(gui,times(1)).getAction();
        verify(state.getController(),times(1)).step(game,GUI.ACTION.ARROW_UP,null,1000,10);
        verify(state.getViewer(),times(1)).draw(gui);
    }

    @Test
    public void stepColorSelection() throws IOException {
        ColorSelection model = mock(ColorSelection.class);
        state = new ColorTestState(model);

        when(gui.getHeight()).thenReturn(10);
        when(gui.getActionAndChar()).thenReturn(new GUI.Input(GUI.ACTION.SELECT, 'J'));

        state.step(game,gui,1000);

        verify(gui,times(1)).getActionAndChar();
        verify(state.getController(),times(1)).step(game,GUI.ACTION.SELECT,'J',1000,10);
        verify(state.getViewer(),times(1)).draw(gui);
    }
}