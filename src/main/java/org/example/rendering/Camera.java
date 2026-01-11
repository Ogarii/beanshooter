package org.example.rendering;


import org.example.utils.Vector3;

public class Camera {
    private Vector3 position;
    private Vector3 target;
    private float zoom;
    
    public Camera() {
        this.position = new Vector3(0, 0, 0);
        this.target = new Vector3(400, 300, 0);
        this.zoom = 1.0f;
    }
    
    public void update(Vector3 targetPosition) {
        // Smooth camera follow
        float dx = targetPosition.x - target.x;
        float dy = targetPosition.y - target.y;
        
        target.x += dx * 0.1f;
        target.y += dy * 0.1f;
        
        position.x = target.x;
        position.y = target.y;
    }
    
    public Vector3 getPosition() {
        return position;
    }
    
    public float getZoom() {
        return zoom;
    }
    
    public void setZoom(float zoom) {
        this.zoom = Math.max(0.5f, Math.min(2.0f, zoom));
    }
}