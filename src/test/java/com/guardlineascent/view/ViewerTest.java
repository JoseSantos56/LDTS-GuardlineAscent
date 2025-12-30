package com.guardlineascent.view;

import com.guardlineascent.gui.GUI;
import com.guardlineascent.model.Position;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.mockito.Mockito.*;

public class ViewerTest {
    private static class StringViewer extends Viewer<String>{
        StringViewer(String model){
            super(model);
        }

        @Override
        public void drawModel(GUI gui){
            gui.drawCharacter("#FFFFFF",'T',new Position(0,0));
        }
    }

    private StringViewer viewer;
    private GUI gui;

    @BeforeEach
    void setUp(){
        viewer = new StringViewer("Teste");
        gui = mock(GUI.class);
    }

    @Test
    public void draw() throws IOException {
        viewer.draw(gui);
        verify(gui).clear();
        verify(gui,times(1)).drawCharacter("#FFFFFF",'T',new Position(0,0));
        verify(gui).refresh();
    }

    @Test
    public void getModel(){
        Assertions.assertEquals("Teste",viewer.getModel());
    }
}
