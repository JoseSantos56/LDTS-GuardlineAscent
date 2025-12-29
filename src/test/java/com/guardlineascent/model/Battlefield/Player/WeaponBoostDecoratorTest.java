package com.guardlineascent.model.Battlefield.Player;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class WeaponBoostDecoratorTest {

    @Test
    public void weaponBoostDecoratorStatsTest() {
        Player playerMock = mock(Player.class);

        when(playerMock.getDamagePerBullet()).thenReturn(15);
        when(playerMock.getCooldown()).thenReturn(100L);

        WeaponBoostDecorator weaponBoostDecorator = new WeaponBoostDecorator(playerMock);

        assertEquals(30, weaponBoostDecorator.getDamagePerBullet());
        assertEquals(50L, weaponBoostDecorator.getCooldown());

        verify(playerMock, times(1)).getDamagePerBullet();
        verify(playerMock, times(1)).getCooldown();
    }
}
