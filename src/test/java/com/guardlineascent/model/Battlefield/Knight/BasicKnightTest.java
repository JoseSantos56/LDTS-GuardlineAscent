package com.guardlineascent.model.Battlefield.Knight;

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
    public void getDamagePerHit(){
        int result = knight.getDamagePerHit();
        Assertions.assertEquals(32,result);
    }

    @Test
    public void getHp(){
        int result = knight.getHp();
        Assertions.assertEquals(240,result);
    }

    @Test
    public void getCooldown(){
        long result = knight.getCooldown();
        Assertions.assertEquals(2400,result);
    }

    @Test
    public void getSpeed(){
        int result = knight.getSpeed();
        Assertions.assertEquals(480,result);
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
        boolean result = knight.canStrike(2401);
        Assertions.assertTrue(result);
    }

    @Test
    public void canStrike(){
        boolean result = knight.canStrike(2400);
        Assertions.assertTrue(result);
    }

    @Test
    public void canStrikeLow(){
        boolean result = knight.canStrike(2399);
        Assertions.assertFalse(result);
    }

    @Test
    public void canMoveHigh(){
        boolean result = knight.canMove(481);
        Assertions.assertTrue(result);
    }

    @Test
    public void canMove(){
        boolean result = knight.canMove(480);
        Assertions.assertTrue(result);
    }

    @Test
    public void canMoveLow(){
        boolean result = knight.canMove(479);
        Assertions.assertFalse(result);
    }

}
