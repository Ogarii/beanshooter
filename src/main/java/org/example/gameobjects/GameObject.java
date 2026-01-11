package org.example.gameobjects;


import org.example.utils.Vector3;

public abstract class GameObject {
    protected Vector3 position;
    protected Vector3 velocity;
    protected boolean active;
    protected float rotation;
    
    public GameObject(Vector3 position) {
        this.position = position;
        this.velocity = new Vector3();
        this.active = true;
        this.rotation = 0;
    }

    public abstract void update();
    
    public Vector3 getPosition() {
        return position;
    }
    
    public void setPosition(Vector3 position) {
        this.position = position;
    }
    
    public Vector3 getVelocity() {
        return velocity;
    }
    
    public void setVelocity(Vector3 velocity) {
        this.velocity = velocity;
    }
    
    public boolean isActive() {
        return active;
    }
    
    public void setActive(boolean active) {
        this.active = active;
    }
    
    public float getRotation() {
        return rotation;
    }
    
    public void setRotation(float rotation) {
        this.rotation = rotation;
    }
    
    public boolean collidesWith(GameObject other) {
        float distance = position.distance(other.position);
        return distance < 20; // Simple collision radius
    }
}