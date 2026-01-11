package org.example.main;

import org.example.gameobjects.Bean;
import org.example.gameobjects.Enemy;
import org.example.gameobjects.Projectile;
import org.example.input.InputHandler;
import org.example.ui.HUD;
import org.example.utils.GameConstants;
import org.example.utils.ScoreManager;
import org.example.rendering.Renderer;
import org.example.ui.Menu;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GameMain extends JPanel implements Runnable {
    private Thread gameThread;
    private boolean running = false;
    private GameState gameState = GameState.MENU;

    private Renderer renderer;
    private Menu menu;
    private HUD hud;
    private InputHandler inputHandler;
    private Bean player;
    private ScoreManager scoreManager;

    private Timer enemySpawnTimer;
    private Timer collisionCheckTimer;

    public GameMain() {
        setPreferredSize(new Dimension(
                GameConstants.WINDOW_WIDTH,
                GameConstants.WINDOW_HEIGHT
        ));
        setFocusable(true);
        setBackground(Color.BLACK);

        // Initialize timers FIRST
        setupTimers();

        // Then initialize other components
        initComponents();

        // Start the game loop
        startGame();
    }

    private void setupTimers() {
        // Timer for periodic enemy spawning
        enemySpawnTimer = new Timer(2000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (gameState == GameState.PLAYING && player != null) {
                    // Spawn enemies with player as target
                    Enemy.spawnEnemy(player);
                }
            }
        });

        // Timer for collision checking
        collisionCheckTimer = new Timer(50, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (gameState == GameState.PLAYING) {
                    checkCollisions();
                }
            }
        });
    }

    private void initComponents() {
        renderer = new Renderer();
        menu = new Menu(this);
        hud = new HUD();
        scoreManager = ScoreManager.getInstance();
        player = new Bean(); // Create player here

        inputHandler = new InputHandler(this);
        addKeyListener(inputHandler);
        addMouseListener(inputHandler);
        addMouseMotionListener(inputHandler);

        // Start with menu state (timers are already initialized)
        setGameState(GameState.MENU);
    }

    public void startGame() {
        if (running) return;
        running = true;
        gameThread = new Thread(this);
        gameThread.start();
    }

    @Override
    public void run() {
        long lastTime = System.nanoTime();
        double nsPerTick = 1000000000.0 / GameConstants.TARGET_FPS;
        double delta = 0;

        while (running) {
            long now = System.nanoTime();
            delta += (now - lastTime) / nsPerTick;
            lastTime = now;

            while (delta >= 1) {
                update();
                delta--;
            }

            render();

            try {
                Thread.sleep(2);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    private void update() {
        switch (gameState) {
            case MENU:
                // No updates needed for menu
                break;
            case PLAYING:
                player.update();
                Enemy.updateAll();
                Projectile.updateAll();
                checkGameOver();
                break;
            case PAUSED:
            case GAME_OVER:
                // No updates in these states
                break;
        }
    }

    private void checkCollisions() {
        // Check collisions between projectiles and enemies
        for (Projectile projectile : Projectile.getProjectiles()) {
            for (Enemy enemy : Enemy.getEnemies()) {
                if (projectile.isActive() && enemy.isActive() &&
                        projectile.collidesWith(enemy)) {
                    projectile.destroy();
                    enemy.takeDamage(50);
                }
            }
        }

        // Check collisions between player and enemies
        for (Enemy enemy : Enemy.getEnemies()) {
            if (enemy.isActive() && player.isActive() &&
                    enemy.collidesWith(player)) {
                player.takeDamage(10);
                enemy.destroy();
                scoreManager.addScore(GameConstants.SCORE_ENEMY_HIT);
            }
        }
    }

    private void checkGameOver() {
        if (!player.isActive()) {
            setGameState(GameState.GAME_OVER);
        }
    }

    private void render() {
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;

        switch (gameState) {
            case MENU:
                menu.render(g2d);
                break;
            case PLAYING:
                renderer.render(g2d, player, scoreManager);
                hud.render(g2d, player);
                break;
            case PAUSED:
                renderer.render(g2d, player, scoreManager);
                hud.render(g2d, player);
                hud.renderPauseMenu(g2d);
                break;
            case GAME_OVER:
                renderer.render(g2d, player, scoreManager);
                hud.render(g2d, player);
                hud.renderGameOver(g2d, scoreManager.getScore());
                break;
        }
    }

    public void setGameState(GameState state) {
        this.gameState = state;

        switch (state) {
            case PLAYING:
                // Reset game objects
                scoreManager.reset();
                player = new Bean(); // Create new player
                Enemy.clearAll();
                Projectile.clearAll();

                // Start timers
                enemySpawnTimer.start();
                collisionCheckTimer.start();
                break;

            case GAME_OVER:
                // Stop timers
                enemySpawnTimer.stop();
                collisionCheckTimer.stop();
                break;

            case MENU:
                // Reset and stop timers
                enemySpawnTimer.stop();
                collisionCheckTimer.stop();
                break;

            case PAUSED:
                // Keep timers running but don't update
                break;
        }
    }

    // Getters
    public GameState getGameState() { return gameState; }
    public Bean getPlayer() { return player; }
    public Menu getMenu() { return menu; }
    public ScoreManager getScoreManager() { return scoreManager; }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame(GameConstants.WINDOW_TITLE);
            GameMain game = new GameMain();

            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(game);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setResizable(false);
            frame.setVisible(true);

            game.requestFocusInWindow();
        });
    }
}