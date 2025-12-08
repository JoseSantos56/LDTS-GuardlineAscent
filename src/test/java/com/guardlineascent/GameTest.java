package com.guardlineascent;

import com.guardlineascent.model.Game;
import com.guardlineascent.ui.Home;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.mockito.Mockito.mock;

public class GameTest {
    private Game game;

    @BeforeEach
    void setUp() {
        try {
            game = new Game();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Test
    void startInHomescreen(){
        assertInstanceOf(Home.class, game.getCurrentScreen());
    }

//    @Test
//    void testExit(){
//        Home home = (Home)game.getCurrentScreen();
//        home.setIndex(2);
//        KeyStroke enterKey = mock(KeyStroke.class);
//        Mockito.when(enterKey.getKeyType()).thenReturn(KeyType.Enter);
//    }

//    @Test
//    void testscreeninicialization(){
//        Screen mockScreen = mock(Screen.class);
//        Game game = new Game();
//
//
//        game.run();
//
//    }
}