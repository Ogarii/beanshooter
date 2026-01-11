package org.example.rendering;

import java.awt.*;
import java.awt.geom.Ellipse2D;

public class ProjectileModel {
    public static void render(Graphics2D g2d, float x, float y, float size) {
        // Draw projectile with glow effect
        GradientPaint gradient = new GradientPaint(
            x - size, y - size, Color.YELLOW,
            x + size, y + size, Color.ORANGE
        );
        
        g2d.setPaint(gradient);
        g2d.fillOval((int)(x - size), (int)(y - size), 
                    (int)(size * 2), (int)(size * 2));
        
        // Add highlight
        g2d.setColor(Color.WHITE);
        g2d.fillOval((int)(x - size * 0.3), (int)(y - size * 0.3), 
                    (int)(size * 0.6), (int)(size * 0.6));
        
        // Add border
        g2d.setColor(Color.ORANGE.darker());
        g2d.setStroke(new BasicStroke(2));
        g2d.drawOval((int)(x - size), (int)(y - size), 
                    (int)(size * 2), (int)(size * 2));
    }
}