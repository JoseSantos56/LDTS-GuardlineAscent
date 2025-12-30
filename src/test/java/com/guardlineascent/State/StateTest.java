package com.guardlineascent.State;

import com.guardlineascent.Game;
import com.guardlineascent.controller.Controller;
import com.guardlineascent.gui.GUI;
import com.guardlineascent.model.ColorSelection;
import com.guardlineascent.state.State;
import com.guardlineascent.view.Viewer;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.awt.*;
import java.io.IOException;

import static org.mockito.Mockito.*;

public class StateTest {

    private class StringTestState extends State<String>{
        StringTestState(String model, Viewer<String> viewer, Controller<String> controller){
            super(model, viewer, controller);
        }
    }

    private class ColorTestState extends State<ColorSelection>{
        ColorTestState(ColorSelection model, Viewer<ColorSelection> viewer, Controller<ColorSelection> controller){
            super(model, viewer, controller);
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
        Viewer<String> viewer = mock(Viewer.class);
        Controller<String> controller = mock(Controller.class);
        state = new StringTestState(model,viewer,controller);
        Assertions.assertEquals(model,state.getModel());
    }

    @Test
    public void step() throws IOException {
        String model = "Teste";
        Viewer<String> viewer = mock(Viewer.class);
        Controller<String> controller = mock(Controller.class);
        state = new StringTestState(model,viewer,controller);

        when(gui.getHeight()).thenReturn(10);
        when(gui.getAction()).thenReturn(GUI.ACTION.ARROW_UP);

        state.step(game,gui,1000);

        verify(gui,times(1)).getAction();
        verify(controller,times(1)).step(game,GUI.ACTION.ARROW_UP,null,1000,10);
        verify(viewer,times(1)).draw(gui);
    }

    @Test
    public void stepColorSelection() throws IOException {
        ColorSelection model = mock(ColorSelection.class);
        Viewer<ColorSelection> viewer = mock(Viewer.class);
        Controller<ColorSelection> controller = mock(Controller.class);
        state = new ColorTestState(model,viewer,controller);

        when(gui.getHeight()).thenReturn(10);
        when(gui.getActionAndChar()).thenReturn(new GUI.Input(GUI.ACTION.SELECT, 'J'));

        state.step(game,gui,1000);

        verify(gui,times(1)).getActionAndChar();
        verify(controller,times(1)).step(game,GUI.ACTION.SELECT,'J',1000,10);
        verify(viewer,times(1)).draw(gui);
    }
}
