package com.guardlineascent.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class GameOverTest {

    @Test
    public void testConstructor() {

        int expectedHp = 0;
        long expectedTime = 50000L;

        GameOver gameOver = new GameOver(expectedHp, expectedTime);

        assertEquals(expectedHp, gameOver.getFinalHp());
        assertEquals(expectedTime, gameOver.getTotalTime());

        assertEquals("#000000", gameOver.getBackgroundColor());
        assertEquals("#FFFFFF", gameOver.getStringColor());
        assertEquals("#FFDD00", gameOver.getHighlightColor());
    }
}
