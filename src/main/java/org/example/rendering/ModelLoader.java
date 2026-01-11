package org.example.rendering;

import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Path2D;

public class ModelLoader {
    
    public static Shape createBeanShape(float x, float y, float rotation, float size) {
        Path2D.Float beanShape = new Path2D.Float();
        
        // Create bean-like shape
        float width = size * 2;
        float height = size;
        
        // Main bean body (ellipse)
        Ellipse2D.Float body = new Ellipse2D.Float(
            x - width/2, y - height/2, width, height
        );
        
        // Create a bean shape by combining shapes
        beanShape.append(body, false);
        
        // Add stem
        float stemWidth = size * 0.2f;
        float stemHeight = size * 0.3f;
        Path2D.Float stem = new Path2D.Float();
        stem.moveTo(x - stemWidth/2, y - height/2);
        stem.curveTo(
            x - stemWidth/2, y - height/2 - stemHeight,
            x + stemWidth/2, y - height/2 - stemHeight,
            x + stemWidth/2, y - height/2
        );
        
        beanShape.append(stem, true);
        
        // Rotate the shape
        if (rotation != 0) {
            beanShape.transform(
                AffineTransform.getRotateInstance(
                    Math.toRadians(rotation), x, y
                )
            );
        }
        
        return beanShape;
    }
    
    public static Shape createEnemyShape(float x, float y, float size) {
        // Create a circular enemy with spikes
        Path2D.Float enemyShape = new Path2D.Float();
        
        // Main circle
        enemyShape.append(new Ellipse2D.Float(
            x - size, y - size, size * 2, size * 2
        ), false);
        
        // Add spikes
        int spikes = 6;
        for (int i = 0; i < spikes; i++) {
            double angle = 2 * Math.PI * i / spikes;
            float spikeX = x + (float)Math.cos(angle) * size * 1.5f;
            float spikeY = y + (float)Math.sin(angle) * size * 1.5f;
            
            enemyShape.moveTo(x, y);
            enemyShape.lineTo(spikeX, spikeY);
        }
        
        // Add eyes
        float eyeSize = size * 0.3f;
        enemyShape.append(new Ellipse2D.Float(
            x - size/2 - eyeSize/2, y - eyeSize/2, eyeSize, eyeSize
        ), false);
        enemyShape.append(new Ellipse2D.Float(
            x + size/2 - eyeSize/2, y - eyeSize/2, eyeSize, eyeSize
        ), false);
        
        return enemyShape;
    }
    
    public static Shape createProjectileShape(float x, float y, float size) {
        // Simple circle for projectile
        return new Ellipse2D.Float(
            x - size, y - size, size * 2, size * 2
        );
    }
}