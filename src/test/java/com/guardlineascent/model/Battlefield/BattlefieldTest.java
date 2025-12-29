package com.guardlineascent.model.Battlefield;

import com.guardlineascent.model.Battlefield.Knight.BasicKnight;
import com.guardlineascent.model.Battlefield.Knight.Knight;
import com.guardlineascent.model.Battlefield.Knight.KnightBoostDecorator;
import com.guardlineascent.model.Battlefield.Knight.KnightDecorator;
import com.guardlineascent.model.Battlefield.Player.Player;
import com.guardlineascent.model.Battlefield.Player.ShieldHpUpdateEvent;
import com.guardlineascent.model.Battlefield.Shooter.BasicShooter;
import com.guardlineascent.model.Battlefield.Shooter.Shooter;
import com.guardlineascent.model.Battlefield.Shooter.ShooterBoostDecorator;
import com.guardlineascent.model.Battlefield.Shooter.ShooterDecorator;
import com.guardlineascent.model.Position;
import net.jqwik.api.ForAll;
import net.jqwik.api.Property;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Arrays;
import java.util.List;

public class BattlefieldTest {
    private Battlefield battlefield;
    private Player mockPlayer;
    private Viewport mockViewport;

    @BeforeEach
    void setUp() {
        mockPlayer = Mockito.mock(Player.class);
        mockViewport = Mockito.mock(Viewport.class);
        battlefield = new Battlefield(mockPlayer, mockViewport, 48, 26, 20);
    }

    @Test
    public void hasShield() {
        Assertions.assertFalse(battlefield.hasShield());
    }

    @Test
    public void getPlayer() {
        Assertions.assertEquals(mockPlayer, battlefield.getPlayer());
    }

    @Test
    public void getWalls() {
        Assertions.assertNull(battlefield.getWalls());
    }

    @Test
    public void getObstacles() {
        Assertions.assertNull(battlefield.getObstacles());
    }

    @Test
    public void getDelimiters() {
        Assertions.assertNull(battlefield.getDelimiters());
    }

    @Test
    public void getShooters() {
        Assertions.assertNull(battlefield.getShooters());
    }

    @Test
    public void getKnights() {
        Assertions.assertNull(battlefield.getKnights());
    }

    @Test
    public void getGem() {
        Assertions.assertNull(battlefield.getGem());
    }

    @Test
    public void getTotalPauseTime() {
        Assertions.assertEquals(0, battlefield.getTotalPauseTime());
    }

    @Property
    public void addPauseTime(@ForAll long time) {
        mockPlayer = Mockito.mock(Player.class);
        mockViewport = Mockito.mock(Viewport.class);
        battlefield = new Battlefield(mockPlayer, mockViewport, 48, 26, 0);
        battlefield.addPauseTime(time);
        Assertions.assertEquals(time, battlefield.getTotalPauseTime());
    }

    @Test
    public void getInitialBattlefieldTime() {
        Assertions.assertEquals(20, battlefield.getInitialBattlefieldTime());
    }

    @Test
    public void setShooters() {
        List<Shooter> shooters = Arrays.asList(new BasicShooter(2, 4), new ShooterDecorator(new BasicShooter(2, 4)), new ShooterBoostDecorator(new BasicShooter(2, 4)));
        battlefield.setShooters(shooters);
        Assertions.assertEquals(shooters, battlefield.getShooters());
    }

    @Test
    public void setKnights() {
        List<Knight> knights = Arrays.asList(new BasicKnight(2, 4), new KnightDecorator(new BasicKnight(2, 4)), new KnightBoostDecorator(new BasicKnight(2, 4)));
        battlefield.setKnights(knights);
        Assertions.assertEquals(knights, battlefield.getKnights());
    }

    @Test
    public void setWalls() {
        List<Wall> walls = Arrays.asList(new Wall(0, 1), new Wall(0, 2));
        battlefield.setWalls(walls);
        Assertions.assertEquals(walls, battlefield.getWalls());
    }

    @Test
    public void setObstacles() {
        List<Obstacle> Obstacles = Arrays.asList(new Obstacle(2, 4), new Obstacle(4, 6));
        battlefield.setObstacles(Obstacles);
        Assertions.assertEquals(Obstacles, battlefield.getObstacles());
    }

    @Test
    public void setDelimiters() {
        List<Delimiter> delimiters = Arrays.asList(new Delimiter(2, 4), new Delimiter(4, 6));
        battlefield.setDelimiters(delimiters);
        Assertions.assertEquals(delimiters, battlefield.getDelimiters());
    }

    @Test
    public void setGem() {
        Gem gem = new Gem(40, 60);
        battlefield.setGem(gem);
        Assertions.assertEquals(gem, battlefield.getGem());
    }

    @Test
    public void initialLevel() {
        Assertions.assertEquals(0, battlefield.getCurrentLevel());
    }

    @Test
    public void lessThanFirstDelimiter() {
        Position mockPosition = Mockito.mock(Position.class);

        Mockito.when(mockPlayer.getPosition()).thenReturn(mockPosition);
        Mockito.when(mockPosition.getY()).thenReturn(49);

        battlefield.update();

        Assertions.assertEquals(0, battlefield.getCurrentLevel());
    }

    @Test
    public void equalToFirstDelimiter() {
        Position mockPosition = Mockito.mock(Position.class);

        Mockito.when(mockPlayer.getPosition()).thenReturn(mockPosition);
        Mockito.when(mockPosition.getY()).thenReturn(48);

        battlefield.update();

        Assertions.assertEquals(0, battlefield.getCurrentLevel());
    }

    @Test
    public void moreThanFirstDelimiter() {
        Position mockPosition = Mockito.mock(Position.class);

        Mockito.when(mockPlayer.getPosition()).thenReturn(mockPosition);
        Mockito.when(mockPosition.getY()).thenReturn(47);

        battlefield.update();

        Assertions.assertEquals(1, battlefield.getCurrentLevel());
    }

    @Test
    public void lessThanSecondDelimiter() {
        Position mockPosition = Mockito.mock(Position.class);

        Mockito.when(mockPlayer.getPosition()).thenReturn(mockPosition);
        Mockito.when(mockPosition.getY()).thenReturn(27);

        battlefield.update();

        Assertions.assertEquals(1, battlefield.getCurrentLevel());
    }

    @Test
    public void equalToSecondDelimiter() {
        Position mockPosition = Mockito.mock(Position.class);

        Mockito.when(mockPlayer.getPosition()).thenReturn(mockPosition);
        Mockito.when(mockPosition.getY()).thenReturn(26);

        battlefield.update();

        Assertions.assertEquals(1, battlefield.getCurrentLevel());
    }

    @Test
    public void moreThanSecondDelimiter() {
        Position mockPosition = Mockito.mock(Position.class);

        Mockito.when(mockPlayer.getPosition()).thenReturn(mockPosition);
        Mockito.when(mockPosition.getY()).thenReturn(25);

        battlefield.update();

        Assertions.assertEquals(2, battlefield.getCurrentLevel());
    }

    @Test
    public void lastPossibleHeight() {
        Position mockPosition = Mockito.mock(Position.class);

        Mockito.when(mockPlayer.getPosition()).thenReturn(mockPosition);
        Mockito.when(mockPosition.getY()).thenReturn(2);

        battlefield.update();

        Assertions.assertEquals(2, battlefield.getCurrentLevel());
    }

    @Test
    public void hasWonF() {
        Assertions.assertFalse(battlefield.hasWon());
    }

    @Test
    public void hasWonT() {
        battlefield.won();
        Assertions.assertTrue(battlefield.hasWon());
    }

    @Test
    public void isClearForPlayer() {
        List<Wall> walls = Arrays.asList(new Wall(0, 1), new Wall(0, 2));
        battlefield.setWalls(walls);
        List<Obstacle> Obstacles = Arrays.asList(new Obstacle(2, 4), new Obstacle(4, 6));
        battlefield.setObstacles(Obstacles);
        List<Shooter> shooters = Arrays.asList(new BasicShooter(13, 4), new ShooterDecorator(new BasicShooter(2, 23)), new ShooterBoostDecorator(new BasicShooter(20, 4)));
        battlefield.setShooters(shooters);
        List<Knight> knights = Arrays.asList(new BasicKnight(5, 4), new KnightDecorator(new BasicKnight(20, 3)), new KnightBoostDecorator(new BasicKnight(2, 7)));
        battlefield.setKnights(knights);
        Assertions.assertFalse(battlefield.isClearForPlayer(new Position(0, 1)));
        Assertions.assertFalse(battlefield.isClearForPlayer(new Position(2, 4)));
        Assertions.assertFalse(battlefield.isClearForPlayer(new Position(13, 4)));
        Assertions.assertFalse(battlefield.isClearForPlayer(new Position(2, 7)));
        Assertions.assertTrue(battlefield.isClearForPlayer(new Position(4, 35)));
    }

    @Test
    public void isClearForKnights() {
        Mockito.when(mockPlayer.getPosition()).thenReturn(new Position(4, 4));
        List<Obstacle> Obstacles = Arrays.asList(new Obstacle(2, 4), new Obstacle(4, 6));
        battlefield.setObstacles(Obstacles);
        List<Knight> knights = Arrays.asList(new BasicKnight(5, 4), new KnightDecorator(new BasicKnight(20, 3)), new KnightBoostDecorator(new BasicKnight(2, 7)));
        battlefield.setKnights(knights);
        mockPlayer.setPosition(new Position(4, 4));
        battlefield.setGem(new Gem(10, 10));
        Assertions.assertFalse(battlefield.isClearForKnight(new Position(4, 6)));
        Assertions.assertFalse(battlefield.isClearForKnight(new Position(2, 7)));
        Assertions.assertFalse(battlefield.isClearForKnight(new Position(4, 4)));
        Assertions.assertFalse(battlefield.isClearForKnight(new Position(10, 10)));
        Assertions.assertTrue(battlefield.isClearForKnight(new Position(3, 10)));
    }

    @Test
    public void onShieldHpUpdate(){
        ShieldHpUpdateEvent shield = Mockito.mock(ShieldHpUpdateEvent.class);
        Mockito.when(shield.getNewHp()).thenReturn(7000);
        battlefield.onShieldHpUpdate(shield);
        Assertions.assertEquals(7000,battlefield.getShieldHp());
    }

    @Test
    public void getBackgroundColor(){
        Assertions.assertEquals("#424242",battlefield.getBackgroundColor());
    }

    @Test
    public void getStringColor(){
        Assertions.assertEquals("#FFFFFF",battlefield.getStringColor());
    }

    @Test
    public void getViewport(){
        Assertions.assertEquals(mockViewport,battlefield.getViewport());
    }

    @Test
    public void addAndRemoveBullets(){
        Bullet bullet = new Bullet(new Position(4,5),Direction.UP,40,true);
        List<Bullet> bullets = Arrays.asList(bullet);
        battlefield.addBullet(bullet);
        Assertions.assertEquals(bullets,battlefield.getBullets());
        Bullet bullet2 = new Bullet(new Position(7,5),Direction.UP,40,true);
        battlefield.addBullet(bullet2);
        List<Bullet> bullets2 = Arrays.asList(bullet,bullet2);
        Assertions.assertEquals(bullets2,battlefield.getBullets());
        battlefield.removeBullet(bullet);
        Assertions.assertEquals(Arrays.asList(bullet2),battlefield.getBullets());
    }
}
