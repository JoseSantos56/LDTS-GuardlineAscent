package com.guardlineascent.model.Battlefield.Player;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class BasicPlayerTest {

    private BasicPlayer player;

    @BeforeEach
    void setUp(){
        player = new BasicPlayer();
    }

    @Test
    public void getDamagePerBullet(){
        int result = player.getDamagePerBullet();
        Assertions.assertEquals(96,result);
    }

    @Test
    public void getHp(){
        int result = player.getHp();
        Assertions.assertEquals(1200,result);
    }

    @Test
    public void getCooldown(){
        long result = player.getCooldown();
        Assertions.assertEquals(1000,result);
    }

    @Test
    public void getSpeed(){
        int result = player.getSpeed();
        Assertions.assertEquals(200,result);
    }

    @Test
    public void takeDamage_high(){
        player.takeDamage(1201);
        Assertions.assertEquals(0,player.getHp());
    }

    @Test
    public void takeDamage(){
        player.takeDamage(1200);
        Assertions.assertEquals(0,player.getHp());
    }

    @Test
    public void takeDamage_low(){
        player.takeDamage(1199);
        Assertions.assertEquals(1,player.getHp());
    }

    @Test
    public void isDead_F(){
        Assertions.assertFalse(player.isDead());
    }

    @Test
    public void isDead_T(){
        player.takeDamage(1200);
        Assertions.assertTrue(player.isDead());
    }

}
