package com.guardlineascent.model.Battlefield;

import com.guardlineascent.model.Position;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ElementTest {
    private Element element;

    @BeforeEach
    void setUp(){
        element = new Element(4,6);
    }

    @Test
    public void getPosition(){
        Position position = element.getPosition();
        Assertions.assertEquals(new Position(4,6),position);
    }

    @Test
    public void setPosition(){
        element.setPosition(new Position(8,10));
        Assertions.assertEquals(new Position(8,10),element.getPosition());
    }

}
