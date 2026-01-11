package org.example.ui;


import org.example.main.GameMain;
import org.example.main.GameState;
import org.example.utils.GameConstants;
import org.example.utils.ScoreManager;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.RoundRectangle2D;

public class Menu {
    private GameMain game;
    private Rectangle playButton;
    private Rectangle quitButton;
    private boolean playHovered = false;
    private boolean quitHovered = false;
    private ScoreManager scoreManager ;

    public Menu(GameMain game) {
        this.game = game;
        int centerX = GameConstants.WINDOW_WIDTH / 2;
        playButton = new Rectangle(centerX - 100, 250, 200, 50);
        quitButton = new Rectangle(centerX - 100, 350, 200, 50);
    }
    
    public void update() {
        // Check mouse hover
        Point mousePos = MouseInfo.getPointerInfo().getLocation();
        SwingUtilities.convertPointFromScreen(mousePos, game);
        
        playHovered = playButton.contains(mousePos);
        quitHovered = quitButton.contains(mousePos);
    }
    
    public void render(Graphics2D g2d) {
        // Draw semi-transparent overlay
        g2d.setColor(GameConstants.MENU_BG);
        g2d.fillRect(0, 0, GameConstants.WINDOW_WIDTH, GameConstants.WINDOW_HEIGHT);
        
        // Draw title
        g2d.setFont(GameConstants.TITLE_FONT);
        g2d.setColor(Color.GREEN);
        
        FontMetrics fm = g2d.getFontMetrics();
        String title = "BEAN SHOOTER 3D";
        int titleWidth = fm.stringWidth(title);
        g2d.drawString(title, (GameConstants.WINDOW_WIDTH - titleWidth) / 2, 150);
        
        // Draw subtitle
        g2d.setFont(GameConstants.SMALL_FONT);
        g2d.setColor(Color.WHITE);
        String subtitle = "Defend your bean garden!";
        int subtitleWidth = g2d.getFontMetrics().stringWidth(subtitle);
        g2d.drawString(subtitle, (GameConstants.WINDOW_WIDTH - subtitleWidth) / 2, 200);
        
        // Draw buttons
        drawButton(g2d, playButton, "PLAY GAME", playHovered);
        drawButton(g2d, quitButton, "QUIT", quitHovered);
        
        // Draw instructions
        g2d.setFont(new Font("Arial", Font.PLAIN, 14));
        g2d.setColor(Color.LIGHT_GRAY);
        String[] instructions = {
            "CONTROLS:",
            "WASD - Move",
            "Mouse - Aim",
            "Click or SPACE - Shoot",
            "ESC - Pause/Resume"
        };
        
        int y = 450;
        for (String line : instructions) {
            int lineWidth = g2d.getFontMetrics().stringWidth(line);
            g2d.drawString(line, (GameConstants.WINDOW_WIDTH - lineWidth) / 2, y);
            y += 20;
        }
        
        // Draw high score
        g2d.setFont(GameConstants.HUD_FONT);
        g2d.setColor(Color.YELLOW);
        String highScore = "High Score: " + ScoreManager.getInstance().getHighScore();
        int hsWidth = g2d.getFontMetrics().stringWidth(highScore);
        g2d.drawString(highScore, (GameConstants.WINDOW_WIDTH - hsWidth) / 2, 550);
    }
    
    private void drawButton(Graphics2D g2d, Rectangle rect, String text, boolean hovered) {
        // Draw button background
        g2d.setColor(hovered ? GameConstants.MENU_BUTTON_HOVER : GameConstants.MENU_BUTTON);
        g2d.fillRoundRect(rect.x, rect.y, rect.width, rect.height, 20, 20);
        
        // Draw button border
        g2d.setColor(Color.WHITE);
        g2d.setStroke(new BasicStroke(2));
        g2d.drawRoundRect(rect.x, rect.y, rect.width, rect.height, 20, 20);
        
        // Draw button text
        g2d.setFont(GameConstants.MENU_FONT);
        g2d.setColor(hovered ? Color.YELLOW : Color.WHITE);
        FontMetrics fm = g2d.getFontMetrics();
        int textWidth = fm.stringWidth(text);
        int textHeight = fm.getHeight();
        g2d.drawString(text, 
            rect.x + (rect.width - textWidth) / 2,
            rect.y + (rect.height + textHeight) / 2 - 5);
    }
    
    public void checkMouseClick(int x, int y) {
        if (playButton.contains(x, y)) {
            game.setGameState(GameState.PLAYING);
        } else if (quitButton.contains(x, y)) {
            System.exit(0);
        }
    }
}