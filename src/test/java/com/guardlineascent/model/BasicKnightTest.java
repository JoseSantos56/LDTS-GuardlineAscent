package com.guardlineascent.model;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class BasicKnightTest {

    private BasicKnight knight;

    @BeforeEach
    void setUp(){
        knight = new BasicKnight(4,6);
    }

    @Test
    public void BasicKnight(){
        Assertions.assertEquals(new Position(4,6),knight.getPosition());
        Assertions.assertEquals(240,knight.getHp());
        Assertions.assertEquals(21,knight.getDamagePerHit());
        Assertions.assertEquals(2000,knight.getCooldown());
        Assertions.assertEquals(640,knight.getSpeed());
    }

    @Test
    public void getDamagePerHit(){
        int result = knight.getDamagePerHit();
        Assertions.assertEquals(21,result);
    }

    @Test
    public void getHp(){
        int result = knight.getHp();
        Assertions.assertEquals(240,result);
    }

    @Test
    public void getCooldown(){
        long result = knight.getCooldown();
        Assertions.assertEquals(2000,result);
    }

    @Test
    public void getSpeed(){
        int result = knight.getSpeed();
        Assertions.assertEquals(640,result);
    }

    @Test
    public void takeDamage_high(){
        knight.takeDamage(241);
        Assertions.assertEquals(0,knight.getHp());
    }

    @Test
    public void takeDamage(){
        knight.takeDamage(240);
        Assertions.assertEquals(0,knight.getHp());
    }

    @Test
    public void takeDamage_low(){
        knight.takeDamage(239);
        Assertions.assertEquals(1,knight.getHp());
    }

    @Test
    public void isDead_F(){
        Assertions.assertFalse(knight.isDead());
    }

    @Test
    public void isDead_T(){
        knight.takeDamage(240);
        Assertions.assertTrue(knight.isDead());
    }

    @Test
    public void canStrikeHigh(){
        boolean result = knight.canStrike(2001);
        Assertions.assertTrue(result);
    }

    @Test
    public void canStrike(){
        boolean result = knight.canStrike(2000);
        Assertions.assertTrue(result);
    }

    @Test
    public void canStrikeLow(){
        boolean result = knight.canStrike(1999);
        Assertions.assertFalse(result);
    }

    @Test
    public void canMoveHigh(){
        boolean result = knight.canMove(641);
        Assertions.assertTrue(result);
    }

    @Test
    public void canMove(){
        boolean result = knight.canMove(640);
        Assertions.assertTrue(result);
    }

    @Test
    public void canMoveLow(){
        boolean result = knight.canMove(639);
        Assertions.assertFalse(result);
    }

}
