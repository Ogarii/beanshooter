package org.example.gameobjects;


import org.example.utils.GameConstants;
import org.example.utils.Vector3;

import java.util.ArrayList;
import java.util.List;

public class Projectile extends GameObject {
    private static List<Projectile> projectiles = new ArrayList<>();
    
    private GameObject owner;
    private long creationTime;
    
    public Projectile(Vector3 position, Vector3 velocity, GameObject owner) {
        super(position);
        this.velocity = velocity;
        this.owner = owner;
        this.creationTime = System.currentTimeMillis();
        projectiles.add(this);
    }
    
    @Override
    public void update() {
        position = position.add(velocity);
        
        // Remove if lifetime expired
        if (System.currentTimeMillis() - creationTime > GameConstants.PROJECTILE_LIFETIME) {
            destroy();
            return;
        }
        
        // Remove if out of bounds
        if (position.x < -50 || position.x > GameConstants.WINDOW_WIDTH + 50 ||
            position.y < -50 || position.y > GameConstants.WINDOW_HEIGHT + 50) {
            destroy();
        }
    }
    
    public void destroy() {
        active = false;
    }
    
    public static void updateAll() {
        for (int i = projectiles.size() - 1; i >= 0; i--) {
            Projectile p = projectiles.get(i);
            if (p.isActive()) {
                p.update();
            } else {
                projectiles.remove(i);
            }
        }
    }
    
    public static List<Projectile> getProjectiles() {
        return new ArrayList<>(projectiles);
    }
    
    public static void clearAll() {
        projectiles.clear();
    }
    
    public GameObject getOwner() {
        return owner;
    }
}