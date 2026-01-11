package org.example.rendering;

import java.awt.*;
import java.awt.geom.AffineTransform;

public class BeanModel {
    public static void render(Graphics2D g2d, float x, float y, float rotation, float size) {
        // Save original transform
        AffineTransform originalTransform = g2d.getTransform();
        
        // Apply rotation
        g2d.rotate(Math.toRadians(rotation), x, y);
        
        // Draw bean body
        g2d.setColor(new Color(139, 69, 19)); // Brown
        g2d.fillOval((int)(x - size), (int)(y - size/2), (int)(size * 2), (int)size);
        
        // Draw bean highlight
        g2d.setColor(new Color(160, 82, 45)); // Lighter brown
        g2d.fillOval((int)(x - size * 0.75), (int)(y - size/2 * 0.75), 
                    (int)(size * 1.5), (int)(size * 0.75));
        
        // Draw bean stem
        g2d.setColor(new Color(85, 107, 47)); // Dark olive
        int stemWidth = (int)(size * 0.2);
        int stemHeight = (int)(size * 0.4);
        g2d.fillRect((int)(x - stemWidth/2), (int)(y - size/2 - stemHeight), 
                    stemWidth, stemHeight);
        
        // Draw bean face (optional)
        g2d.setColor(Color.BLACK);
        int eyeSize = (int)(size * 0.15);
        g2d.fillOval((int)(x - size/2 - eyeSize/2), (int)(y - eyeSize/2), eyeSize, eyeSize);
        g2d.fillOval((int)(x + size/2 - eyeSize/2), (int)(y - eyeSize/2), eyeSize, eyeSize);
        
        // Draw smile
        g2d.drawArc((int)(x - size/3), (int)(y), (int)(size * 0.66), (int)(size * 0.33), 0, -180);
        
        // Restore original transform
        g2d.setTransform(originalTransform);
    }
}