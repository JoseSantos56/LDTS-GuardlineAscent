package com.guardlineascent.model.Battlefield.Player;

import com.guardlineascent.model.Position;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

public class PlayerDecoratorTest {
    private Player player;
    private PlayerDecorator playerDecorator;

    @BeforeEach
    void setUp(){
        player = Mockito.mock(Player.class);
        playerDecorator = new PlayerDecorator(player);
    }

    @Test
    public void getHp(){
        when(player.getHp()).thenReturn(1200);
        Assertions.assertEquals(1200,playerDecorator.getHp());
    }

    @Test
    public void getDamagePerBullet(){
        when(player.getDamagePerBullet()).thenReturn(96);
        Assertions.assertEquals(96,playerDecorator.getDamagePerBullet());
    }

    @Test
    public void getSpeed(){
        when(player.getSpeed()).thenReturn(200);
        Assertions.assertEquals(200,playerDecorator.getSpeed());
    }

    @Test
    public void getCooldown(){
        when(player.getCooldown()).thenReturn(1000L);
        Assertions.assertEquals(1000,playerDecorator.getCooldown());
    }

    @Test
    public void getPosition(){
        Position position = new Position(40,70);
        when(player.getPosition()).thenReturn(position);
        Assertions.assertEquals(position,playerDecorator.getPosition());
    }

    @Test
    public void setPosition(){
        Position position = new Position(40,70);
        playerDecorator.setPosition(position);
        verify(player).setPosition(position);
    }

    @Test
    public void takeDamage(){
        playerDecorator.takeDamage(1000);
        verify(player).takeDamage(1000);
    }

    @Test
    public void isDead(){
        when(player.isDead()).thenReturn(Boolean.FALSE);
        Assertions.assertFalse(playerDecorator.isDead());
        when(player.isDead()).thenReturn(Boolean.TRUE);
        Assertions.assertTrue(playerDecorator.isDead());
    }

}
