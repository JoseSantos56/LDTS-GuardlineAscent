package com.guardlineascent.model;

import com.guardlineascent.model.Battlefield.Knight.Knight;
import com.guardlineascent.model.Battlefield.Knight.KnightDecorator;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class KnigthDecoratorTest {

    @Test
    public void knigthDecoratorDelegationTest() {
        Knight knightMock = mock(Knight.class);

        Position position = new Position(5,5);

        when(knightMock.getHp()).thenReturn(200);
        when(knightMock.getDamagePerHit()).thenReturn(50);
        when(knightMock.getCooldown()).thenReturn(1000L);
        when(knightMock.getSpeed()).thenReturn(100);
        when(knightMock.getPosition()).thenReturn(position);
        when(knightMock.isDead()).thenReturn(false);

        KnightDecorator knightDecorator = new KnightDecorator(knightMock);

        assertEquals(200, knightDecorator.getHp());
        assertEquals(50, knightDecorator.getDamagePerHit());
        assertEquals(1000L, knightDecorator.getCooldown());
        assertEquals(100, knightDecorator.getSpeed());
        assertEquals(position, knightDecorator.getPosition());
        assertFalse(knightDecorator.isDead());

        Position newPosition = new Position(10,10);
        knightDecorator.setPosition(newPosition);
        verify(knightMock, times(1)).setPosition(newPosition);

        knightDecorator.takeDamage(30);
        verify(knightMock, times(1)).takeDamage(30);
    }

    @Test
    public void canStrike() {
        Knight knightMock = mock(Knight.class);
        when(knightMock.getCooldown()).thenReturn(100L);
        KnightDecorator knightDecorator = new KnightDecorator(knightMock);

        assertTrue(knightDecorator.canStrike(100));

        assertFalse(knightDecorator.canStrike(199));

        assertTrue(knightDecorator.canStrike(200));

        assertFalse(knightDecorator.canStrike(250));
    }

    @Test
    public void canMove() {
        Knight knightMock = mock(Knight.class);
        when(knightMock.getSpeed()).thenReturn(100);
        KnightDecorator knightDecorator = new KnightDecorator(knightMock);

        assertTrue(knightDecorator.canMove(100));

        assertFalse(knightDecorator.canMove(150));

        assertTrue(knightDecorator.canMove(200));

        when(knightMock.getSpeed()).thenReturn(0);
        assertTrue(knightDecorator.canMove(200));
    }
}
