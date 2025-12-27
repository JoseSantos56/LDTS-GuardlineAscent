package com.guardlineascent.model;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class BasicShooterTest {
    private BasicShooter shooter;

    @BeforeEach
    void setUp(){
        shooter = new BasicShooter(5,10);
    }

    @Test
    public void getDamagePerBullet(){
        int result = shooter.getDamagePerBullet();
        Assertions.assertEquals(36,result);
    }

    @Test
    public void getHp(){
        int result = shooter.getHp();
        Assertions.assertEquals(600,result);
    }

    @Test
    public void getCooldown(){
        long result = shooter.getCooldown();
        Assertions.assertEquals(2420,result);
    }

    @Test
    public void takeDamage_high(){
        shooter.takeDamage(601);
        Assertions.assertEquals(0,shooter.getHp());
    }

    @Test
    public void takeDamage(){
        shooter.takeDamage(600);
        Assertions.assertEquals(0,shooter.getHp());
    }

    @Test
    public void takeDamage_low(){
        shooter.takeDamage(599);
        Assertions.assertEquals(1,shooter.getHp());
    }

    @Test
    public void canShootHigh(){
        Assertions.assertTrue(shooter.canShoot(2421));
    }

    @Test
    public void canShoot(){
        Assertions.assertTrue(shooter.canShoot(2420));
    }

    @Test
    public void canShootLow(){
        Assertions.assertFalse(shooter.canShoot(2419));
    }

    @Test
    public void isDead_F(){
        Assertions.assertFalse(shooter.isDead());
    }

    @Test
    public void isDead_T(){
        shooter.takeDamage(600);
        Assertions.assertTrue(shooter.isDead());
    }
}
