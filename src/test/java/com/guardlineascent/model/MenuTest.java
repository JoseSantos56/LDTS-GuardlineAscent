package com.guardlineascent.model;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MenuTest {
    private Menu menu;

    private int index(Character s){
        if(s == 'h'){
            return 2;
        }
        return 1;
    }

    @BeforeEach
    public void setUp(){
        menu = new Menu(null,null,null);
    }

    @Test
    public void minUp(){
        setUp();
        menu.selectPreviousOption();
        Assertions.assertEquals(2,menu.getCurrentOption());
    }

    @Test
    public void maxDown(){
        setUp();
        menu.setCurrentOption(index('h'));
        menu.selectNextOption();
        Assertions.assertEquals(0,menu.getCurrentOption());
    }
}