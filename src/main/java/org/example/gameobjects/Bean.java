package org.example.gameobjects;

import org.example.input.InputHandler;
import org.example.utils.GameConstants;
import org.example.utils.Vector3;

import java.awt.event.KeyEvent;

public class Bean extends GameObject {
    private int health;
    private long lastShotTime;
    private boolean shooting;
    
    public Bean() {
        super(new Vector3(400, 300, 0));
        this.health = GameConstants.PLAYER_HEALTH;
        this.lastShotTime = 0;
        this.shooting = false;
    }
    
    @Override
    public void update() {
        // Movement
        float speed = GameConstants.PLAYER_SPEED;
        if (InputHandler.isKeyPressed(KeyEvent.VK_W)) {
            position.y -= speed;
        }
        if (InputHandler.isKeyPressed(KeyEvent.VK_S)) {
            position.y += speed;
        }
        if (InputHandler.isKeyPressed(KeyEvent.VK_A)) {
            position.x -= speed;
        }
        if (InputHandler.isKeyPressed(KeyEvent.VK_D)) {
            position.x += speed;
        }
        
        // Boundary check
        position.x = Math.max(30, Math.min(GameConstants.WINDOW_WIDTH - 30, position.x));
        position.y = Math.max(30, Math.min(GameConstants.WINDOW_HEIGHT - 30, position.y));
        
        // Rotation towards mouse
        Vector3 mousePos = InputHandler.getMousePosition();
        if (mousePos != null) {
            float dx = mousePos.x - position.x;
            float dy = mousePos.y - position.y;
            rotation = (float) Math.toDegrees(Math.atan2(dy, dx));
        }
        
        // Shooting
        if (shooting && System.currentTimeMillis() - lastShotTime > GameConstants.PLAYER_SHOOT_COOLDOWN) {
            shoot();
            lastShotTime = System.currentTimeMillis();
        }
    }
    
    private void shoot() {
        float angle = (float) Math.toRadians(rotation);
        Vector3 direction = new Vector3(
            (float) Math.cos(angle),
            (float) Math.sin(angle),
            0
        ).normalize();
        
        new Projectile(
            new Vector3(position.x, position.y, 0),
            direction.multiply(GameConstants.PROJECTILE_SPEED),
            this
        );
    }
    
    public void takeDamage(int damage) {
        health = Math.max(0, health - damage);
        if (health <= 0) {
            active = false;
        }
    }
    
    public int getHealth() {
        return health;
    }
    
    public void setShooting(boolean shooting) {
        this.shooting = shooting;
    }
    
    public boolean isShooting() {
        return shooting;
    }
}