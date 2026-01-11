package org.example.utils;

public class Vector3 {
    public float x, y, z;
    
    public Vector3() {
        this(0, 0, 0);
    }
    
    public Vector3(float x, float y, float z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }
    
    public Vector3 add(Vector3 other) {
        return new Vector3(x + other.x, y + other.y, z + other.z);
    }
    
    public Vector3 subtract(Vector3 other) {
        return new Vector3(x - other.x, y - other.y, z - other.z);
    }
    
    public Vector3 multiply(float scalar) {
        return new Vector3(x * scalar, y * scalar, z * scalar);
    }
    
    public float length() {
        return (float) Math.sqrt(x * x + y * y + z * z);
    }
    
    public Vector3 normalize() {
        float len = length();
        if (len > 0) {
            return new Vector3(x / len, y / len, z / len);
        }
        return new Vector3(0, 0, 0);
    }
    
    public float distance(Vector3 other) {
        float dx = x - other.x;
        float dy = y - other.y;
        float dz = z - other.z;
        return (float) Math.sqrt(dx * dx + dy * dy + dz * dz);
    }
    
    public Vector3 limit(float max) {
        if (length() > max) {
            return normalize().multiply(max);
        }
        return this;
    }
    
    public float dot(Vector3 other) {
        return x * other.x + y * other.y + z * other.z;
    }
    
    @Override
    public String toString() {
        return String.format("(%.2f, %.2f, %.2f)", x, y, z);
    }
}