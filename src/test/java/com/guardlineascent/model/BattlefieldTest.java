package com.guardlineascent.model;

import com.guardlineascent.view.Viewport;
import net.jqwik.api.ForAll;
import net.jqwik.api.Property;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.Mockito;

import java.util.Arrays;
import java.util.List;

public class BattlefieldTest {
    private Battlefield battlefield;
    private Player mockPlayer;
    private Viewport mockViewport;

    @BeforeEach
    void setUp(){
        mockPlayer = Mockito.mock(Player.class);
        mockViewport = Mockito.mock(Viewport.class);
        battlefield = new Battlefield(mockPlayer,mockViewport,40,80,0);
    }
    @Test
    public void hasShield(){  //
        Assertions.assertFalse(battlefield.hasShield());
    }

    @Test
    public void getPlayer(){
        Assertions.assertEquals(mockPlayer,battlefield.getPlayer());
    }

    @Test
    public void getWalls(){
        Assertions.assertNull(battlefield.getWalls());
    }

    @Test
    public void getObstacles(){
        Assertions.assertNull(battlefield.getObstacles());
    }

    @Test
    public void getDelimiters(){
        Assertions.assertNull(battlefield.getDelimiters());
    }

    @Test
    public void getShooters(){
        Assertions.assertNull(battlefield.getShooters());
    }

    @Test
    public void getKnights(){
        Assertions.assertNull(battlefield.getKnights());
    }

    @Test
    public void getGem(){
        Assertions.assertNull(battlefield.getGem());
    }

    @Test
    public void getTotalPauseTime(){
        Assertions.assertEquals(0,battlefield.getTotalPauseTime());
    }

    @Property
    public void addPauseTime(@ForAll long time){
        mockPlayer = Mockito.mock(Player.class);
        mockViewport = Mockito.mock(Viewport.class);
        battlefield = new Battlefield(mockPlayer,mockViewport,40,80,0);
        battlefield.addPauseTime(time);
        Assertions.assertEquals(time,battlefield.getTotalPauseTime());
    }

    @Test
    public void getInitialBattlefieldTime(){
        Assertions.assertEquals(0,battlefield.getInitialBattlefieldTime());
    }

    @Test
    public void setShooters(){
        List<Shooter> shooters = Arrays.asList(new BasicShooter(2,4),new ShooterDecorator(new BasicShooter(2,4)),new ShooterBoostDecorator(new BasicShooter(2,4)));
        battlefield.setShooters(shooters);
        Assertions.assertEquals(shooters,battlefield.getShooters());
    }

    @Test
    public void setKnights(){
        List<Knight> knights = Arrays.asList(new BasicKnight(2,4),new KnightDecorator(new BasicKnight(2,4)),new KnightBoostDecorator(new BasicKnight(2,4)));
        battlefield.setKnights(knights);
        Assertions.assertEquals(knights,battlefield.getKnights());
    }

    @Test
    public void setWalls(){
        List<Wall> walls = Arrays.asList(new Wall(2,4), new Wall(4,6));
        battlefield.setWalls(walls);
        Assertions.assertEquals(walls,battlefield.getWalls());
    }

    @Test
    public void setObstacles(){
        List<Obstacle> Obstacles = Arrays.asList(new Obstacle(2,4), new Obstacle(4,6));
        battlefield.setObstacles(Obstacles);
        Assertions.assertEquals(Obstacles,battlefield.getObstacles());
    }

    @Test
    public void setDelimiters(){
        List<Delimiter> delimiters = Arrays.asList(new Delimiter(2,4), new Delimiter(4,6));
        battlefield.setDelimiters(delimiters);
        Assertions.assertEquals(delimiters,battlefield.getDelimiters());
    }

    @Test
    public void setGem(){
        Gem gem = new Gem(40,60);
        battlefield.setGem(gem);
        Assertions.assertEquals(gem,battlefield.getGem());
    }

    @Test
    public void addListener(){
        LevelEventsListener mockListener = Mockito.mock(LevelEventsListener.class);

        Position mockPosition = Mockito.mock(Position.class);

        Mockito.when(mockPlayer.getPosition()).thenReturn(mockPosition);
        Mockito.when(mockPosition.getY()).thenReturn(30);

        battlefield.addListener(mockListener);

        battlefield.update();

        Assertions.assertEquals(2,battlefield.getCurrentLevel());
    }

}
