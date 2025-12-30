package com.guardlineascent.view;

import com.guardlineascent.gui.GUI;
import com.guardlineascent.model.Battlefield.*;
import com.guardlineascent.model.Battlefield.Knight.Knight;
import com.guardlineascent.model.Battlefield.Player.Player;
import com.guardlineascent.model.Battlefield.Shooter.Shooter;
import com.guardlineascent.model.Position;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.mockito.Mockito.*;

public class BattlefieldViewerTest {
    private BattlefieldViewer battlefieldViewer;
    private GUI gui;
    private Battlefield model;
    private Viewport vp;
    private Player player;

    @BeforeEach
    void setUp() {
        player = mock(Player.class);
        vp = mock(Viewport.class);
        model = mock(Battlefield.class);
        gui = mock(GUI.class);

        battlefieldViewer = new BattlefieldViewer(model);

        when(model.getPlayer()).thenReturn(player);

        when(model.getViewport()).thenReturn(vp);

        when(model.getBackgroundColor()).thenReturn("#FFFFFF");

        when(model.getWalls()).thenReturn(Arrays.asList());
        when(model.getShooters()).thenReturn(Arrays.asList());
        when(model.getObstacles()).thenReturn(Arrays.asList());
        when(model.getDelimiters()).thenReturn(Arrays.asList());
        when(model.getKnights()).thenReturn(Arrays.asList());
        when(model.getBullets()).thenReturn(Arrays.asList());

        Gem gem = mock(Gem.class);
        when(model.getGem()).thenReturn(gem);
        when(gem.getPosition()).thenReturn(new Position(20, 20));

        when(vp.isVisible(any(Position.class))).thenReturn(false);

        when(vp.worldToScreen(any(Position.class))).thenReturn(new Position(10, 10));
        when(player.getPosition()).thenReturn(new Position(10, 10));

        when(player.getHp()).thenReturn(10);
        when(model.getStringColor()).thenReturn("#FFFFFF");

        when(model.getCurrentLevel()).thenReturn(0);

    }

    @Test
    public void drawBackground() {
        when(model.getBackgroundColor()).thenReturn("#FFFFFF");

        battlefieldViewer.drawModel(gui);

        verify(gui, times(1)).drawFill("#FFFFFF");
    }

    @Test
    public void drawWalls() {
        Position worldPos = new Position(4, 6);
        Position screenPos = new Position(8, 12);

        Wall wall = mock(Wall.class);
        when(model.getWalls()).thenReturn(Arrays.asList(wall));
        when(wall.getPosition()).thenReturn(worldPos);


        when(vp.isVisible(worldPos)).thenReturn(true);
        when(vp.worldToScreen(worldPos)).thenReturn(screenPos);

        battlefieldViewer.drawModel(gui);


        verify(gui, times(1)).drawWall(screenPos);

    }

    @Test
    public void drawShootersDead() {
        Position worldPos = new Position(4, 6);
        Position screenPos = new Position(8, 12);

        Shooter shooter = mock(Shooter.class);
        when(model.getShooters()).thenReturn(Arrays.asList(shooter));
        when(shooter.getPosition()).thenReturn(worldPos);


        when(vp.isVisible(worldPos)).thenReturn(true);
        when(vp.worldToScreen(worldPos)).thenReturn(screenPos);

        when(shooter.isDead()).thenReturn(false);
        battlefieldViewer.drawModel(gui);

        verify(gui, times(1)).drawShooter(screenPos, false);

    }

    @Test
    public void drawShootersAlive() {
        Position worldPos = new Position(4, 6);
        Position screenPos = new Position(8, 12);

        Shooter shooter = mock(Shooter.class);
        when(model.getShooters()).thenReturn(Arrays.asList(shooter));
        when(shooter.getPosition()).thenReturn(worldPos);


        when(vp.isVisible(worldPos)).thenReturn(true);
        when(vp.worldToScreen(worldPos)).thenReturn(screenPos);

        when(shooter.isDead()).thenReturn(true);
        battlefieldViewer.drawModel(gui);

        verify(gui, times(1)).drawShooter(screenPos, true);

    }

    @Test
    public void drawObstacles() {
        Position worldPos = new Position(4, 6);
        Position screenPos = new Position(8, 12);

        Obstacle obstacle = mock(Obstacle.class);
        when(model.getObstacles()).thenReturn(Arrays.asList(obstacle));
        when(obstacle.getPosition()).thenReturn(worldPos);


        when(vp.isVisible(worldPos)).thenReturn(true);
        when(vp.worldToScreen(worldPos)).thenReturn(screenPos);

        battlefieldViewer.drawModel(gui);

        verify(gui, times(1)).drawObstacle(screenPos);

    }

    @Test
    public void drawDelimiter() {
        Position worldPos = new Position(4, 6);
        Position screenPos = new Position(8, 12);

        Delimiter delimiter = mock(Delimiter.class);
        when(model.getDelimiters()).thenReturn(Arrays.asList(delimiter));
        when(delimiter.getPosition()).thenReturn(worldPos);


        when(vp.isVisible(worldPos)).thenReturn(true);
        when(vp.worldToScreen(worldPos)).thenReturn(screenPos);

        battlefieldViewer.drawModel(gui);

        verify(gui, times(1)).drawDelimiter(screenPos);

    }

    @Test
    public void drawKnightDead() {
        Position worldPos = new Position(4, 6);
        Position screenPos = new Position(8, 12);

        Knight knight = mock(Knight.class);
        when(model.getKnights()).thenReturn(Arrays.asList(knight));
        when(knight.getPosition()).thenReturn(worldPos);


        when(vp.isVisible(worldPos)).thenReturn(true);
        when(vp.worldToScreen(worldPos)).thenReturn(screenPos);

        when(knight.isDead()).thenReturn(false);

        battlefieldViewer.drawModel(gui);

        verify(gui, times(1)).drawKnight(screenPos, false);

    }

    @Test
    public void drawKnightAlive() {
        Position worldPos = new Position(4, 6);
        Position screenPos = new Position(8, 12);

        Knight knight = mock(Knight.class);
        when(model.getKnights()).thenReturn(Arrays.asList(knight));
        when(knight.getPosition()).thenReturn(worldPos);


        when(vp.isVisible(worldPos)).thenReturn(true);
        when(vp.worldToScreen(worldPos)).thenReturn(screenPos);

        when(knight.isDead()).thenReturn(true);

        battlefieldViewer.drawModel(gui);

        verify(gui, times(1)).drawKnight(screenPos, true);

    }

    @Test
    public void drawGem() {
        Position worldPos = new Position(4, 6);
        Position screenPos = new Position(8, 12);

        Gem gem = mock(Gem.class);
        when(model.getGem()).thenReturn(gem);
        when(gem.getPosition()).thenReturn(worldPos);


        when(vp.isVisible(worldPos)).thenReturn(true);
        when(vp.worldToScreen(worldPos)).thenReturn(screenPos);

        battlefieldViewer.drawModel(gui);

        verify(gui, times(1)).drawGem(screenPos);

    }

    @Test
    public void drawBulletEnenmy() {
        Position worldPos = new Position(4, 6);
        Position screenPos = new Position(8, 12);

        Bullet bullet = mock(Bullet.class);
        when(model.getBullets()).thenReturn(Arrays.asList(bullet));
        when(bullet.getPosition()).thenReturn(worldPos);


        when(vp.isVisible(worldPos)).thenReturn(true);
        when(vp.worldToScreen(worldPos)).thenReturn(screenPos);

        when(bullet.isFromEnemy()).thenReturn(false);

        battlefieldViewer.drawModel(gui);

        verify(gui, times(1)).drawBullet(screenPos,false);

    }

    @Test
    public void drawBulletNoEnenmy() {
        Position worldPos = new Position(4, 6);
        Position screenPos = new Position(8, 12);

        Bullet bullet = mock(Bullet.class);
        when(model.getBullets()).thenReturn(Arrays.asList(bullet));
        when(bullet.getPosition()).thenReturn(worldPos);


        when(vp.isVisible(worldPos)).thenReturn(true);
        when(vp.worldToScreen(worldPos)).thenReturn(screenPos);

        when(bullet.isFromEnemy()).thenReturn(true);

        battlefieldViewer.drawModel(gui);

        verify(gui, times(1)).drawBullet(screenPos,true);

    }

}
