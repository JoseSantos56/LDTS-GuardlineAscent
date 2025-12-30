//package com.guardlineascent.view;
//
//import com.guardlineascent.gui.GUI;
//import com.guardlineascent.model.Battlefield.Battlefield;
//import com.guardlineascent.model.Battlefield.Gem;
//import com.guardlineascent.model.Battlefield.Player.Player;
//import com.guardlineascent.model.Battlefield.Viewport;
//import com.guardlineascent.model.Battlefield.Wall;
//import com.guardlineascent.model.Position;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//
//import java.util.Arrays;
//
//import static org.mockito.Mockito.*;
//
//public class BattlefieldViewerTest {
//    private BattlefieldViewer battlefieldViewer;
//    private GUI gui;
//    private Battlefield model;
//    private Viewport vp;
//    private Player player;
//
//    @BeforeEach
//    void setUp(){
//        player = mock(Player.class);
//        vp = mock(Viewport.class);
//        model = mock(Battlefield.class);
//        gui = mock(GUI.class);
//
//        battlefieldViewer = new BattlefieldViewer(model);
//
//        when(model.getPlayer()).thenReturn(player);
//
//        when(model.getViewport()).thenReturn(vp);
//
//        when(model.getBackgroundColor()).thenReturn("#FFFFFF");
//
//        when(model.getWalls()).thenReturn(Arrays.asList());
//        when(model.getShooters()).thenReturn(Arrays.asList());
//        when(model.getObstacles()).thenReturn(Arrays.asList());
//        when(model.getDelimiters()).thenReturn(Arrays.asList());
//        when(model.getKnights()).thenReturn(Arrays.asList());
//        when(model.getBullets()).thenReturn(Arrays.asList());
//
//        Gem gem = mock(Gem.class);
//        when(model.getGem()).thenReturn(gem);
//        when(gem.getPosition()).thenReturn(new Position(20,20));
//
//        when(vp.isVisible(any(Position.class))).thenReturn(false);
//
//        when(vp.worldToScreen(any(Position.class))).thenReturn(new Position(10,10));
//        when(player.getPosition()).thenReturn(new Position(10,10));
//
//        when(player.getHp()).thenReturn(10);
//        when(model.getStringColor()).thenReturn("#FFFFFF");
//
//        when(model.getCurrentLevel()).thenReturn(0);
//
//    }
//
//    @Test
//    public void drawBackground(){
//        when(model.getBackgroundColor()).thenReturn("#FFFFFF");
//
//        battlefieldViewer.drawModel(gui);
//
//        verify(gui,times(1)).drawFill("#FFFFFF");
//    }

//    @Test
//    public void drawModelWalls(){
//        Position worldPos = new Position(4,6);
//        Position screenPos = new Position(8,12);
//
//        when(model.getBackgroundColor()).thenReturn("#FFFFFF");
//
//        Wall wall = mock(Wall.class);
//        when(model.getWalls()).thenReturn(Arrays.asList(wall));
//        when(wall.getPosition()).thenReturn(worldPos);
//
//
//        when(vp.isVisible(worldPos)).thenReturn(true);
//        when(vp.worldToScreen(worldPos)).thenReturn(screenPos);
//
//        battlefieldViewer.drawModel(gui);
//
//
//        verify(gui).drawFill("#FFFFFF");
//        verify(gui,times(1)).drawWall(screenPos);
//
//    }
//}
