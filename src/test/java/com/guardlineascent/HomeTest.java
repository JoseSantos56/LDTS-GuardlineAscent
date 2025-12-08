package com.guardlineascent;

import com.guardlineascent.ui.Home;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class HomeTest {
    private Home home;

    private int index(Character s){
        if(s == 'h'){
            return 2;
        }
        return 1;
    }

    @BeforeEach
    public void setUp(){
        home = new Home(null,null,null);
    }

    @Test
    public void minUp(){
        setUp();
        home.moveUp();
        Assertions.assertEquals(2,home.getSelectIndex());
    }

    @Test
    public void maxDown(){
        setUp();
        home.setIndex(index('h'));
        home.moveDown();
        Assertions.assertEquals(0,home.getSelectIndex());
    }
}
