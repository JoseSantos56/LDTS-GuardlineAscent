/*package com.guardlineascent;

import com.guardlineascent.gui.GUI;
import com.guardlineascent.state.State;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.mockito.Mockito;

import java.awt.*;
import java.io.IOException;
import java.net.URISyntaxException;

import static org.mockito.Mockito.*;

public class GameTest {
    private Game game;
    private GUI gui;
    private State state;

    @BeforeEach
    public void setUp() throws IOException, URISyntaxException, FontFormatException {
        game = new Game();
        gui = mock(GUI.class);
        state = mock(State.class);
    }

    @Test
    public void setStateTest() {
        game.setState(state);
        game.setState(null);
    }
    @Test
    public void getHomeTest() {
        game.setHomeState();
        game.setSettingsState();
    }

    @Test
    public void getSettingsTest() throws IOException, InterruptedException {
        State spyState = mock(State.class);
        game.setState(spyState);

        doAnswer(invocation -> {
            game.setState(null);
            return null;
        }).when(spyState).step(eq(game), any(), anyLong());

        game.start();

        verify(spyState, times(1)).step(eq(game), any(), anyLong());
    }
}
*/