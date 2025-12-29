package com.guardlineascent.model.Battlefield;

import com.guardlineascent.model.Position;
import net.jqwik.api.ForAll;
import net.jqwik.api.Property;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class BulletTest {

    private Bullet bullet;

    @BeforeEach
    void setUp(){
        bullet = new Bullet(new Position(2,4), Direction.UP,40,true);
    }

    @Test
    public void getDirection(){
        Assertions.assertEquals(Direction.UP,bullet.getDirection());
    }

    @Property
    void damage(@ForAll int damage){
        bullet = new Bullet(new Position(2,4),Direction.UP,damage,true);
        Assertions.assertEquals(damage,bullet.getDamage());
    }

    @Test
    public void getDamage(){
        Assertions.assertEquals(40,bullet.getDamage());
    }

    @Property
    public void isFromEnemy(@ForAll boolean fromEnemy){
        bullet = new Bullet(new Position(2,4),Direction.UP,40,fromEnemy);
        Assertions.assertEquals(fromEnemy,bullet.isFromEnemy());
    }

}
