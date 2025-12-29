package com.guardlineascent.model.Battlefield.Player;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ShielHpUpdateEventTest {

    @Test
    public void shielHpUpdateEventConstructorAndGetterTest() {
        int expectedHp = 50;
        ShieldHpUpdateEvent event = new ShieldHpUpdateEvent(expectedHp);

        assertEquals(expectedHp, event.getNewHp());
    }
}
