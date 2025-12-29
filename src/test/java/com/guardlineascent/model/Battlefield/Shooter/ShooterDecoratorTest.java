package com.guardlineascent.model.Battlefield.Shooter;

import com.guardlineascent.model.Position;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class ShooterDecoratorTest {

    @Test
    public void shooterDecoratorDelegationTest() {
        Shooter shooterMock = mock(Shooter.class);

        when(shooterMock.getHp()).thenReturn(100);
        when(shooterMock.getDamagePerBullet()).thenReturn(10);
        when(shooterMock.getCooldown()).thenReturn(500);
        when(shooterMock.isDead()).thenReturn(false);
        Position position = new Position(10,20);
        when(shooterMock.getPosition()).thenReturn(position);

        ShooterDecorator shooterDecorator = new ShooterDecorator(shooterMock);

        assertEquals(100,shooterDecorator.getHp());
        assertEquals(10,shooterDecorator.getDamagePerBullet());
        assertEquals(500,shooterDecorator.getCooldown());
        assertEquals(position, shooterDecorator.getPosition());
        assertFalse(shooterDecorator.isDead());

        shooterDecorator.takeDamage(20);
        verify(shooterMock, times(1)).takeDamage(20);
    }

    @Test
    public void canShootTest() {
        Shooter shooterMock = mock(Shooter.class);
        when(shooterMock.getCooldown()).thenReturn(100);

        ShooterDecorator shooterDecorator = new ShooterDecorator(shooterMock);

        assertTrue(shooterDecorator.canShoot(100));

        assertFalse(shooterDecorator.canShoot(199));

        assertTrue(shooterDecorator.canShoot(200));

        assertTrue(shooterDecorator.canShoot(301));
    }
}
