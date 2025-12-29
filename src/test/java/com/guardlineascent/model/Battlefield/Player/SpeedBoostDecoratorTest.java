package com.guardlineascent.model.Battlefield.Player;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class SpeedBoostDecoratorTest {

    @Test
    public void speedDecorateGetSpeedBoost() {
        Player playerMock = mock(Player.class);

        when(playerMock.getSpeed()).thenReturn(40);

        SpeedBoostDecorator speedBoostDecorator = new SpeedBoostDecorator(playerMock);

        assertEquals(10, speedBoostDecorator.getSpeed());

        verify(playerMock, times(1)).getSpeed();
    }
}