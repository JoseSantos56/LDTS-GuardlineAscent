package com.guardlineascent.model.Battlefield.Shooter;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class ShooterBoostDecoratorTest {

    @Test
    public void shootBoostDecoratorStatsTest() {
        Shooter shooterMock = mock(Shooter.class);

        when(shooterMock.getDamagePerBullet()).thenReturn(10);
        when(shooterMock.getCooldown()).thenReturn(20);

        ShooterBoostDecorator shooterBoostDecorator = new ShooterBoostDecorator(shooterMock);

        assertEquals(20, shooterBoostDecorator.getDamagePerBullet());
        assertEquals(10, shooterBoostDecorator.getCooldown());

        verify(shooterMock, times(1)).getDamagePerBullet();
        verify(shooterMock, times(1)).getCooldown();
    }
}
