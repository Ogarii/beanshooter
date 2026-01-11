package org.example.gameobjects;

import org.example.utils.GameConstants;
import org.example.utils.ScoreManager;
import org.example.utils.Vector3;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Enemy extends GameObject {
    private static List<Enemy> enemies = new ArrayList<>();
    private static Random random = new Random();
    private static long lastSpawnTime = 0;

    private int health;
    private Bean target;

    public Enemy(Vector3 position, Bean target) {
        super(position);
        this.target = target;
        this.health = GameConstants.ENEMY_HEALTH;
        this.rotation = random.nextFloat() * 360;
        enemies.add(this);
    }

    @Override
    public void update() {
        if (target != null && target.isActive()) {
            // Move towards player
            Vector3 direction = target.getPosition().subtract(position).normalize();
            velocity = velocity.add(direction.multiply(0.1f)).limit(GameConstants.ENEMY_SPEED);
            position = position.add(velocity);

            // Update rotation
            rotation = (float) Math.toDegrees(Math.atan2(direction.y, direction.x));

            // Check collision with player
            if (position.distance(target.getPosition()) < 30) {
                target.takeDamage(10);
                destroy();
            }
        }

        // Remove if out of bounds
        if (position.x < -100 || position.x > GameConstants.WINDOW_WIDTH + 100 ||
                position.y < -100 || position.y > GameConstants.WINDOW_HEIGHT + 100) {
            destroy();
        }
    }

    public void takeDamage(int damage) {
        health -= damage;
        if (health <= 0) {
            destroy();
            ScoreManager.getInstance().enemyKilled();
        }
    }

    public void destroy() {
        active = false;
    }

    public static void updateAll() {
        // Spawn new enemies
        if (enemies.size() < GameConstants.MAX_ENEMIES &&
                System.currentTimeMillis() - lastSpawnTime > GameConstants.ENEMY_SPAWN_COOLDOWN) {
            // We need to spawn enemies with a valid target
            // This will be handled by GameMain
            lastSpawnTime = System.currentTimeMillis();
        }

        // Update all active enemies
        for (int i = enemies.size() - 1; i >= 0; i--) {
            Enemy enemy = enemies.get(i);
            if (enemy.isActive()) {
                enemy.update();
            } else {
                enemies.remove(i);
            }
        }
    }

    // Change this to a public static method that GameMain can call
    public static void spawnEnemy(Bean player) {
        if (player == null) return;

        // Spawn from random edge
        int side = random.nextInt(4);
        Vector3 position = new Vector3();

        switch (side) {
            case 0: // Top
                position = new Vector3(random.nextInt(GameConstants.WINDOW_WIDTH), -50, 0);
                break;
            case 1: // Right
                position = new Vector3(GameConstants.WINDOW_WIDTH + 50, random.nextInt(GameConstants.WINDOW_HEIGHT), 0);
                break;
            case 2: // Bottom
                position = new Vector3(random.nextInt(GameConstants.WINDOW_WIDTH), GameConstants.WINDOW_HEIGHT + 50, 0);
                break;
            case 3: // Left
                position = new Vector3(-50, random.nextInt(GameConstants.WINDOW_HEIGHT), 0);
                break;
        }

        new Enemy(position, player);
    }

    public static List<Enemy> getEnemies() {
        return new ArrayList<>(enemies);
    }

    public static void clearAll() {
        enemies.clear();
    }

    public int getHealth() {
        return health;
    }
}