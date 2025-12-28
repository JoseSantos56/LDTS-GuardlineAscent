package com.guardlineascent.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class ShieldDecoratorTest {

    @Test
    public void shieldDecoratorInitialStateTest() {
        Player playerMock = mock(Player.class);
        ShieldDecorator shieldDecorator = new ShieldDecorator(playerMock);

        shieldDecorator.changeShield();
    }

    @Test
    public void takeDamageWithShieldTest() {
        Player playerMock = mock(Player.class);
        ShieldDecorator shieldDecorator = new ShieldDecorator(playerMock);

        shieldDecorator.takeDamage(100);

        verify(playerMock, times(1)).takeDamage(100);
    }

    @Test
    public void takeDamageWithShieldActiveTest() {
        Player playerMock = mock(Player.class);
        ShieldDecorator shieldDecorator = new ShieldDecorator(playerMock);

        shieldDecorator.changeShield();

        shieldDecorator.setLevel(1);

        ShieldEventsListener listenerMock = mock(ShieldEventsListener.class);
        shieldDecorator.addListener(listenerMock);

        shieldDecorator.takeDamage(100);

        verify(playerMock, never()).takeDamage(anyInt());
        verify(listenerMock, times(1)).onShieldHpUpdate(any(ShieldHpUpdateEvent.class));
    }

    @Test
    public void shieldBreakTest() {
        Player playerMock = mock(Player.class);
        ShieldDecorator shieldDecorator = new ShieldDecorator(playerMock);

        shieldDecorator.changeShield();
        shieldDecorator.setLevel(0);

        shieldDecorator.takeDamage(1600);

        verify(playerMock, times(1)).takeDamage(100);

        shieldDecorator.takeDamage(50);
        verify(playerMock, times(1)).takeDamage(50);
    }

    @Test
    public void changeShieldWhenEmptyTest() {
        Player playerMock = mock(Player.class);
        ShieldDecorator shieldDecorator = new ShieldDecorator(playerMock);

        shieldDecorator.changeShield();
        shieldDecorator.takeDamage(2000);

        shieldDecorator.changeShield();

        shieldDecorator.takeDamage(10);
        verify(playerMock, atLeastOnce()).takeDamage(anyInt());
    }
}
