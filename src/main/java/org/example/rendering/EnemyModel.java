package org.example.rendering;

import java.awt.*;
import java.awt.geom.Ellipse2D;

public class EnemyModel {
    public static void render(Graphics2D g2d, float x, float y, float rotation, float size, int health) {
        // Draw enemy body
        g2d.setColor(Color.RED);
        g2d.fillOval((int)(x - size), (int)(y - size), (int)(size * 2), (int)(size * 2));
        
        // Draw enemy highlight
        g2d.setColor(Color.PINK);
        g2d.fillOval((int)(x - size * 0.7), (int)(y - size * 0.7), 
                    (int)(size * 1.4), (int)(size * 1.4));
        
        // Draw enemy eyes
        g2d.setColor(Color.WHITE);
        int eyeSize = (int)(size * 0.3);
        g2d.fillOval((int)(x - size/2 - eyeSize/2), (int)(y - eyeSize/2), eyeSize, eyeSize);
        g2d.fillOval((int)(x + size/2 - eyeSize/2), (int)(y - eyeSize/2), eyeSize, eyeSize);
        
        // Draw pupils
        g2d.setColor(Color.BLACK);
        int pupilSize = (int)(size * 0.15);
        g2d.fillOval((int)(x - size/2 - pupilSize/2), (int)(y - pupilSize/2), pupilSize, pupilSize);
        g2d.fillOval((int)(x + size/2 - pupilSize/2), (int)(y - pupilSize/2), pupilSize, pupilSize);
        
        // Draw angry eyebrows
        g2d.setStroke(new BasicStroke(3));
        g2d.drawLine((int)(x - size/2 - eyeSize/2), (int)(y - eyeSize), 
                    (int)(x - size/2 + eyeSize/2), (int)(y - eyeSize/2));
        g2d.drawLine((int)(x + size/2 - eyeSize/2), (int)(y - eyeSize/2), 
                    (int)(x + size/2 + eyeSize/2), (int)(y - eyeSize));
        
        // Draw health bar
        drawHealthBar(g2d, x, y, size, health);
    }
    
    private static void drawHealthBar(Graphics2D g2d, float x, float y, float size, int health) {
        float healthPercent = health / 100.0f;
        int barWidth = (int)(size * 2);
        int barHeight = (int)(size * 0.2);
        int barX = (int)(x - barWidth/2);
        int barY = (int)(y - size - barHeight - 5);
        
        // Background
        g2d.setColor(Color.DARK_GRAY);
        g2d.fillRect(barX, barY, barWidth, barHeight);
        
        // Health
        g2d.setColor(healthPercent > 0.5 ? Color.GREEN : 
                    healthPercent > 0.25 ? Color.YELLOW : Color.RED);
        g2d.fillRect(barX, barY, (int)(barWidth * healthPercent), barHeight);
        
        // Border
        g2d.setColor(Color.BLACK);
        g2d.drawRect(barX, barY, barWidth, barHeight);
    }
}