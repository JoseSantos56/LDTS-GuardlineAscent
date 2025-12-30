/*package com.guardlineascent.controller.Battlefield;

import com.guardlineascent.Game;
import com.guardlineascent.gui.GUI;
import com.guardlineascent.model.Battlefield.*;
import com.guardlineascent.model.Battlefield.Player.ShieldUser;
import com.guardlineascent.model.Battlefield.Player.Player;
import com.guardlineascent.model.Position;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import static org.mockito.Mockito.*;

public class PlayerControllerTest {
    private Battlefield battlefield;
    private PlayerController controller;
    private Viewport viewport;
    private Player player;
    private Game game;
    private Gem gem;

    @BeforeEach
    public void setup() {
        battlefield = mock(Battlefield.class);
        viewport = mock(Viewport.class);
        player = mock(Player.class);
        game = mock(Game.class);
        gem = mock(Gem.class);

        when(battlefield.getViewport()).thenReturn(viewport);
        when(battlefield.getPlayer()).thenReturn(player);
        when(battlefield.getGem()).thenReturn(gem);
        when(player.getPosition()).thenReturn(new Position(10, 10));
        when(gem.getPosition()).thenReturn(new Position(50, 50));

        when(player.getCooldown()).thenReturn(0L);
        when(player.getSpeed()).thenReturn(0L);

        controller = new PlayerController(battlefield);
    }

    @Test
    public void moveUp() {

        when(battlefield.isClearForPlayer(any()).thenReturn(true);

        when(viewport.getMapHeight()).thenReturn(100);
        when(viewport.getScreenHeight()).thenReturn(10);
        when(viewport.getOffset()).thenReturn(0);

        controller.step(game, GUI.ACTION.ARROW_UP, null, 1000L, 0);

        verify(player).setPosition(any();
        verify(viewport).atLeastOnce()).incrementOffset();
    }

    @Test
    public void moveDown() {
        Position current = new Position(10, 10);
        Position next = current.getDown();

        when(player.getPosition()).thenReturn(current);
        when(battlefield.isClearForPlayer(next)).thenReturn(true);

        when(viewport.getScreenHeight()).thenReturn(20);
        when(viewport.getOffset()).thenReturn(5);

        controller.step(game, GUI.ACTION.ARROW_DOWN, null, 5000L, 0);

        verify(player).setPosition(next);
        verify(viewport).decrementOffset();
    }

    @Test
    public void shootAllDirections() {
        when(player.getCooldown()).thenReturn(0L);
        Position pos = new Position(10, 10);

        GUI.ACTION[] shots = {GUI.ACTION.SHOOT_UP, GUI.ACTION.SHOOT_DOWN, GUI.ACTION.SHOOT_LEFT, GUI.ACTION.SHOOT_RIGHT};

        for (int i = 0; i < shots.length; i++) {
            controller.step(game, shots[i], null, 1000L + ( i * 100), 0);
        }
        verify(battlefield, times(4)).addBullet(any(Bullet.class));
    }

    @Test
    public void activeShield() {
        ShieldUser shieldUser = mock(ShieldUser.class);
        when(battlefield.getPlayer()).thenReturn(shieldUser);
        when(((Player) shieldUser).getPosition()).thenReturn(new Position(10, 10));

        controller.step(game, GUI.ACTION.ACTIVATE, null, 5000L, 0);

        verify(shieldUser).changeShield();
    }

    @Test
    public void winCondition() {
        Position gemPos = new Position(10, 10);
        when(player.getPosition()).thenReturn(gemPos);
        when(gem.getPosition()).thenReturn(gemPos);

        controller.step(game, GUI.ACTION.NONE, null, 5000L, 0);

        verify(battlefield).won();
    }

    @Test
    public void collision() {
        Position current = new Position(10, 10);
        when(player.getPosition()).thenReturn(current);
        when(battlefield.isClearForPlayer(any())).thenReturn(false);

        controller.step(game, GUI.ACTION.ARROW_LEFT, null, 5000L, 0);

        verify(player, never()).setPosition(any(Position.class));
    }
}
 */