package org.example.ui;


import org.example.gameobjects.Bean;
import org.example.utils.GameConstants;
import org.example.utils.ScoreManager;

import java.awt.*;

public class HUD {
    private ScoreManager scoreManager;
    
    public HUD() {
        this.scoreManager = ScoreManager.getInstance();
    }
    
    public void render(Graphics2D g2d, Bean player) {
        // Draw semi-transparent HUD background
        g2d.setColor(new Color(0, 0, 0, 150));
        g2d.fillRect(10, 10, 250, 110);
        
        // Set font and color for HUD text
        g2d.setFont(GameConstants.HUD_FONT);
        g2d.setColor(Color.WHITE);
        
        // Draw score
        g2d.drawString("Score: " + scoreManager.getScore(), 20, 40);
        
        // Draw high score
        g2d.drawString("High Score: " + scoreManager.getHighScore(), 20, 70);
        
        // Draw enemies killed
        g2d.drawString("Enemies: " + scoreManager.getEnemiesKilled(), 20, 100);
        
        // Draw player health bar
        if (player != null) {
            drawHealthBar(g2d, player.getHealth(), 280, 15, 200, 25);
        }
        
        // Draw ammo indicator
        drawAmmoIndicator(g2d, 280, 50);
    }
    
    private void drawHealthBar(Graphics2D g2d, int health, int x, int y, int width, int height) {
        // Draw background
        g2d.setColor(Color.DARK_GRAY);
        g2d.fillRect(x, y, width, height);
        
        // Draw health fill
        float healthPercent = health / 100.0f;
        Color healthColor;
        if (healthPercent > 0.6) {
            healthColor = Color.GREEN;
        } else if (healthPercent > 0.3) {
            healthColor = Color.YELLOW;
        } else {
            healthColor = Color.RED;
        }
        
        g2d.setColor(healthColor);
        g2d.fillRect(x, y, (int)(width * healthPercent), height);
        
        // Draw border
        g2d.setColor(Color.WHITE);
        g2d.setStroke(new BasicStroke(2));
        g2d.drawRect(x, y, width, height);
        
        // Draw health text
        g2d.setColor(Color.WHITE);
        g2d.setFont(GameConstants.HUD_FONT);
        String healthText = "Health: " + health + "%";
        int textWidth = g2d.getFontMetrics().stringWidth(healthText);
        g2d.drawString(healthText, x + (width - textWidth) / 2, y + height - 5);
    }
    
    private void drawAmmoIndicator(Graphics2D g2d, int x, int y) {
        g2d.setColor(Color.WHITE);
        g2d.setFont(GameConstants.SMALL_FONT);
        g2d.drawString("Ammo: INFINITE", x, y);
        
        // Draw firing indicator
        g2d.setColor(Color.YELLOW);
        g2d.drawString("READY TO FIRE", x, y + 20);
    }
    
    public void renderPauseMenu(Graphics2D g2d) {
        // Draw pause overlay
        g2d.setColor(new Color(0, 0, 0, 200));
        g2d.fillRect(0, 0, GameConstants.WINDOW_WIDTH, GameConstants.WINDOW_HEIGHT);
        
        // Draw pause text
        g2d.setFont(GameConstants.TITLE_FONT);
        g2d.setColor(Color.YELLOW);
        String pauseText = "GAME PAUSED";
        FontMetrics fm = g2d.getFontMetrics();
        int textWidth = fm.stringWidth(pauseText);
        g2d.drawString(pauseText, 
            (GameConstants.WINDOW_WIDTH - textWidth) / 2,
            GameConstants.WINDOW_HEIGHT / 2 - 50);
        
        // Draw instructions
        g2d.setFont(GameConstants.MENU_FONT);
        g2d.setColor(Color.WHITE);
        String instruction = "Press ESC to resume";
        int instrWidth = g2d.getFontMetrics().stringWidth(instruction);
        g2d.drawString(instruction,
            (GameConstants.WINDOW_WIDTH - instrWidth) / 2,
            GameConstants.WINDOW_HEIGHT / 2 + 50);
    }
    
    public void renderGameOver(Graphics2D g2d, int finalScore) {
        // Draw game over overlay
        g2d.setColor(new Color(0, 0, 0, 220));
        g2d.fillRect(0, 0, GameConstants.WINDOW_WIDTH, GameConstants.WINDOW_HEIGHT);
        
        // Draw game over text
        g2d.setFont(GameConstants.TITLE_FONT);
        g2d.setColor(Color.RED);
        String gameOverText = "GAME OVER";
        FontMetrics fm = g2d.getFontMetrics();
        int textWidth = fm.stringWidth(gameOverText);
        g2d.drawString(gameOverText,
            (GameConstants.WINDOW_WIDTH - textWidth) / 2,
            GameConstants.WINDOW_HEIGHT / 2 - 100);
        
        // Draw final score
        g2d.setFont(new Font("Arial", Font.BOLD, 36));
        g2d.setColor(Color.YELLOW);
        String scoreText = "Final Score: " + finalScore;
        int scoreWidth = g2d.getFontMetrics().stringWidth(scoreText);
        g2d.drawString(scoreText,
            (GameConstants.WINDOW_WIDTH - scoreWidth) / 2,
            GameConstants.WINDOW_HEIGHT / 2);
        
        // Draw restart instruction
        g2d.setFont(GameConstants.MENU_FONT);
        g2d.setColor(Color.WHITE);
        String restartText = "Press ENTER to return to menu";
        int restartWidth = g2d.getFontMetrics().stringWidth(restartText);
        g2d.drawString(restartText,
            (GameConstants.WINDOW_WIDTH - restartWidth) / 2,
            GameConstants.WINDOW_HEIGHT / 2 + 100);
    }
}