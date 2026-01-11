package org.example.input;



import org.example.main.GameMain;
import org.example.main.GameState;
import org.example.utils.Vector3;

import java.awt.event.*;
import java.util.HashSet;
import java.util.Set;

public class InputHandler implements KeyListener, MouseListener, MouseMotionListener {
    private static Set<Integer> pressedKeys = new HashSet<>();
    private static Vector3 mousePosition = new Vector3();
    private static boolean mousePressed = false;
    
    private GameMain game;
    
    public InputHandler(GameMain game) {
        this.game = game;
    }

    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {
        pressedKeys.add(e.getKeyCode());
        
        switch (e.getKeyCode()) {
            case KeyEvent.VK_SPACE:
                if (game.getGameState() == GameState.PLAYING) {
                    game.getPlayer().setShooting(true);
                }
                break;
                
            case KeyEvent.VK_ESCAPE:
                if (game.getGameState() == GameState.PLAYING) {
                    game.setGameState(GameState.PAUSED);
                } else if (game.getGameState() == GameState.PAUSED) {
                    game.setGameState(GameState.PLAYING);
                }
                break;
                
            case KeyEvent.VK_ENTER:
                if (game.getGameState() == GameState.MENU) {
                    game.setGameState(GameState.PLAYING);
                }
                break;
        }
    }
    
    @Override
    public void keyReleased(KeyEvent e) {
        pressedKeys.remove(e.getKeyCode());
        
        if (e.getKeyCode() == KeyEvent.VK_SPACE) {
            if (game.getGameState() == GameState.PLAYING) {
                game.getPlayer().setShooting(false);
            }
        }
    }
    
    @Override
    public void mousePressed(MouseEvent e) {
        mousePressed = true;
        
        if (game.getGameState() == GameState.MENU) {
            game.getMenu().checkMouseClick(e.getX(), e.getY());
        } else if (game.getGameState() == GameState.PLAYING) {
            game.getPlayer().setShooting(true);
        }
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        mousePressed = false;
        
        if (game.getGameState() == GameState.PLAYING) {
            game.getPlayer().setShooting(false);
        }
    }
    
    @Override
    public void mouseMoved(MouseEvent e) {
        mousePosition = new Vector3(e.getX(), e.getY(), 0);
    }
    
    @Override
    public void mouseClicked(MouseEvent e) {
        // Handled in mousePressed
    }
    
    @Override
    public void mouseEntered(MouseEvent e) {}
    
    @Override
    public void mouseExited(MouseEvent e) {}
    
    @Override
    public void mouseDragged(MouseEvent e) {
        mouseMoved(e);
        if (!mousePressed) {
            mousePressed = true;
        }
    }
    
    // Static access methods
    public static boolean isKeyPressed(int keyCode) {
        return pressedKeys.contains(keyCode);
    }
    
    public static org.example.utils.Vector3 getMousePosition() {
        return mousePosition;
    }
    
    public static boolean isMousePressed() {
        return mousePressed;
    }
}