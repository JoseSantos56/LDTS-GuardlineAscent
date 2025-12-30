/*package com.guardlineascent;

import org.junit.jupiter.api.Test;
import org.mockito.MockedConstruction;
import org.mockito.MockedStatic;

import java.awt.*;
import java.io.IOException;
import java.net.URISyntaxException;

import static org.mockito.Mockito.*;

public class ApplicationTest {

    @Test
    public void mainTest() throws IOException, URISyntaxException, InterruptedException, FontFormatException {
        try (MockedConstruction<Game> mockedGame = mockConstruction(Game.class)) {

            Application.main(new String[]{});
            Game game = mockedGame.constructed().get(0);
            verify(game, times(1)).start();
        }
    }
}
*/