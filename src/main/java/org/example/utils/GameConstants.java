package org.example.utils;

import java.awt.Color;
import java.awt.Font;

public class GameConstants {
    // Window settings
    public static final int WINDOW_WIDTH = 800;
    public static final int WINDOW_HEIGHT = 600;
    public static final String WINDOW_TITLE = "Bean Shooter 3D";
    
    // Game settings
    public static final int TARGET_FPS = 60;
    public static final long TARGET_FRAME_TIME = 1000 / TARGET_FPS;
    
    // Player settings
    public static final float PLAYER_SPEED = 5.0f;
    public static final long PLAYER_SHOOT_COOLDOWN = 300;
    public static final int PLAYER_HEALTH = 100;
    
    // Enemy settings
    public static final int MAX_ENEMIES = 20;
    public static final long ENEMY_SPAWN_COOLDOWN = 1500;
    public static final float ENEMY_SPEED = 1.5f;
    public static final int ENEMY_HEALTH = 30;
    
    // Projectile settings
    public static final float PROJECTILE_SPEED = 8.0f;
    public static final long PROJECTILE_LIFETIME = 2000;
    
    // Scoring
    public static final int SCORE_ENEMY_HIT = 50;
    public static final int SCORE_ENEMY_KILL = 100;
    
    // Colors
    public static final Color BACKGROUND_TOP = new Color(100, 149, 237);
    public static final Color BACKGROUND_BOTTOM = new Color(30, 144, 255);
    public static final Color GROUND_COLOR = new Color(34, 139, 34);
    public static final Color BEAN_COLOR = new Color(139, 69, 19);
    public static final Color BEAN_HIGHLIGHT = new Color(160, 82, 45);
    public static final Color BEAN_STEM = new Color(85, 107, 47);
    public static final Color ENEMY_COLOR = Color.RED;
    public static final Color ENEMY_HIGHLIGHT = Color.PINK;
    public static final Color PROJECTILE_COLOR = Color.YELLOW;
    public static final Color MENU_BG = new Color(0, 0, 0, 200);
    public static final Color MENU_BUTTON = new Color(70, 70, 70, 200);
    public static final Color MENU_BUTTON_HOVER = new Color(100, 100, 100, 200);
    
    // Fonts
    public static final Font TITLE_FONT = new Font("Arial", Font.BOLD, 48);
    public static final Font HUD_FONT = new Font("Arial", Font.BOLD, 20);
    public static final Font MENU_FONT = new Font("Arial", Font.PLAIN, 32);
    public static final Font SMALL_FONT = new Font("Arial", Font.PLAIN, 18);
}