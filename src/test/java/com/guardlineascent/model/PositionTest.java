package com.guardlineascent.model;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class PositionTest {
    private Position position;

    @BeforeEach
    void setUp(){
        position = new Position(2,4);
    }

    @Test
    public void position(){
        Assertions.assertEquals(2,position.getX());
        Assertions.assertEquals(4,position.getY());
    }

    @Test
    public void getX(){
        int result = position.getX();
        Assertions.assertEquals(2,result);
    }

    @Test
    public void getY(){
        int result = position.getY();
        Assertions.assertEquals(4,result);
    }

    @Test
    public void getLeft(){
        Position result = position.getLeft();
        Assertions.assertEquals(new Position(1,4),result);
    }

    @Test
    public void getRight(){
        Position result = position.getRight();
        Assertions.assertEquals(new Position(3,4),result);
    }

    @Test
    public void getUp(){
        Position result = position.getUp();
        Assertions.assertEquals(new Position(2,3),result);
    }

    @Test
    public void getDown(){
        Position result = position.getDown();
        Assertions.assertEquals(new Position(2,5),result);
    }

    @Test
    public void equals_equals(){
        Position position2 = new Position(2,4);
        Assertions.assertTrue(position.equals(position2));
    }

    @Test
    public void equals_null(){
        Position position2 = null;
        Assertions.assertFalse(position.equals(position2));
    }

    @Test
    public void equals_class(){
        String a = "a";
        Assertions.assertFalse(position.equals(a));
    }

    @Test
    public void equalsWrongX(){
        Position position2 = new Position(3,4);
        Assertions.assertFalse(position.equals(position2));
    }

    @Test
    public void equalsWrongY(){
        Position position2 = new Position(2,5);
        Assertions.assertFalse(position.equals(position2));
    }

    @Test
    public void equalsWrongBoth(){
        Position position2 = new Position(4,6);
        Assertions.assertFalse(position.equals(position2));
    }

}
