package org.example.rendering;


import org.example.gameobjects.Bean;
import org.example.gameobjects.Enemy;
import org.example.gameobjects.Projectile;
import org.example.utils.GameConstants;
import org.example.utils.ScoreManager;

import java.awt.*;
import java.awt.geom.AffineTransform;

public class Renderer {
    private Camera camera;
    
    public Renderer() {
        this.camera = new Camera();
    }
    
    public void render(Graphics2D g2d, Bean player, ScoreManager scoreManager) {
        // Enable anti-aliasing
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // Draw background gradient
        drawBackground(g2d);
        
        // Draw ground
        drawGround(g2d);
        
        // Update camera
        if (player != null) {
            camera.update(player.getPosition());
        }
        
        // Draw all game objects
        drawEnemies(g2d);
        drawProjectiles(g2d);
        drawBean(g2d, player);
        
        // Draw HUD (separate class will handle this)
    }
    
    private void drawBackground(Graphics2D g2d) {
        GradientPaint gradient = new GradientPaint(
            0, 0, GameConstants.BACKGROUND_TOP,
            0, GameConstants.WINDOW_HEIGHT * 2/3, GameConstants.BACKGROUND_BOTTOM
        );
        g2d.setPaint(gradient);
        g2d.fillRect(0, 0, GameConstants.WINDOW_WIDTH, GameConstants.WINDOW_HEIGHT * 2/3);
    }
    
    private void drawGround(Graphics2D g2d) {
        g2d.setColor(GameConstants.GROUND_COLOR);
        g2d.fillRect(0, GameConstants.WINDOW_HEIGHT * 2/3, 
                    GameConstants.WINDOW_WIDTH, GameConstants.WINDOW_HEIGHT / 3);
        
        // Add ground texture
        g2d.setColor(new Color(0, 100, 0));
        for (int i = 0; i < GameConstants.WINDOW_WIDTH; i += 20) {
            g2d.drawLine(i, GameConstants.WINDOW_HEIGHT * 2/3, 
                        i, GameConstants.WINDOW_HEIGHT);
        }
    }
    
    private void drawBean(Graphics2D g2d, Bean player) {
        if (player != null && player.isActive()) {
            BeanModel.render(g2d, 
                player.getPosition().x, 
                player.getPosition().y,
                player.getRotation(),
                20.0f
            );
        }
    }
    
    private void drawEnemies(Graphics2D g2d) {
        for (Enemy enemy : Enemy.getEnemies()) {
            if (enemy.isActive()) {
                EnemyModel.render(g2d,
                    enemy.getPosition().x,
                    enemy.getPosition().y,
                    enemy.getRotation(),
                    15.0f,
                    enemy.getHealth()
                );
            }
        }
    }
    
    private void drawProjectiles(Graphics2D g2d) {
        for (Projectile projectile : Projectile.getProjectiles()) {
            if (projectile.isActive()) {
                ProjectileModel.render(g2d,
                    projectile.getPosition().x,
                    projectile.getPosition().y,
                    5.0f
                );
            }
        }
    }
}