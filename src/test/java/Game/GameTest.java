package Game;

import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import javax.swing.*;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class GameTest {
    private Game game;

    @BeforeEach
    void setUp(){
        game = new Game();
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