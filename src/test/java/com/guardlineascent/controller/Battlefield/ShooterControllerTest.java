package com.guardlineascent.controller.Battlefield;

import com.guardlineascent.Game;
import com.guardlineascent.gui.GUI;
import com.guardlineascent.model.Battlefield.Battlefield;
import com.guardlineascent.model.Battlefield.Bullet;
import com.guardlineascent.model.Battlefield.Shooter.Shooter;
import com.guardlineascent.model.Battlefield.Player.Player;
import com.guardlineascent.model.Position;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import java.util.Arrays;
import static org.mockito.Mockito.*;

public class ShooterControllerTest {
    private Battlefield battlefield;
    private ShooterController controller;
    private Shooter shooter;
    private Player player;
    private Game game;

    @BeforeEach
    public void setup() {
        battlefield = mock(Battlefield.class);
        shooter = mock(Shooter.class);
        player = mock(Player.class);
        game = mock(Game.class);

        when(battlefield.getShooters()).thenReturn(Arrays.asList(shooter));
        when(battlefield.getPlayer()).thenReturn(player);

        controller = new ShooterController(battlefield);
    }

    @Test
    public void shooterWhenConditionMetTest() {
        when(shooter.isDead()).thenReturn(false);
        when(shooter.getPosition()).thenReturn(new Position(0, 10));
        when(player.getPosition()).thenReturn(new Position(0, 15));
        when(shooter.canShoot(anyLong())).thenReturn(true);
        when(shooter.getDamagePerBullet()).thenReturn(10);

        controller.step(game, GUI.ACTION.NONE, null, 1000L,0);

        verify(battlefield, times(1)).addBullet(any(Bullet.class));
        verify(battlefield, times(1)).update();
    }

    @Test
    public void shooterNotShootWhenDeadTest() {
        when(shooter.isDead()).thenReturn(true);

        controller.step(game, GUI.ACTION.NONE, null, 1000L,0);

        verify(battlefield, never()).addBullet(any());
        verify(battlefield).update();
    }

    @Test
    public void shooterNotShootTooFarTest() {
        when(shooter.isDead()).thenReturn(false);
        when(shooter.getPosition()).thenReturn(new Position(0, 10));
        when(player.getPosition()).thenReturn(new Position(10, 30));
        when(shooter.canShoot(anyLong())).thenReturn(true);

        controller.step(game, GUI.ACTION.NONE, null, 1000L,0);

        verify(battlefield, never()).addBullet(any());
    }

    @Test
    public void shooterNotShootOnColldownTest() {
        when(shooter.isDead()).thenReturn(false);
        when(shooter.getPosition()).thenReturn(new Position(0, 10));
        when(player.getPosition()).thenReturn(new Position(10, 12));
        when(shooter.canShoot(anyLong())).thenReturn(false);

        controller.step(game, GUI.ACTION.NONE, null, 1000L,0);

        verify(battlefield, never()).addBullet(any());
    }
}
