package com.guardlineascent.model.Battlefield;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class WallTest {
    @Test
    public void wallConstructorAndPositionTest() {
        Wall wall = new Wall(15, 25);

        assertEquals(15,wall.getPosition().getX());
        assertEquals(25,wall.getPosition().getY());
    }
}
