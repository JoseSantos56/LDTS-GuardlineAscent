package Game;

import com.googlecode.lanterna.screen.Screen;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class GameTest {

    @Test
    void testscreeninicialization(){
        Screen mockScreen = mock(Screen.class);
        Game game = new Game();


        game.run();

    }
}