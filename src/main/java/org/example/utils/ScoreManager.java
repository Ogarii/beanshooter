package org.example.utils;

public class    ScoreManager {
    private static ScoreManager instance;
    private int score;
    private int highScore;
    private int enemiesKilled;
    
    private ScoreManager() {
        reset();
    }
    
    public static ScoreManager getInstance() {
        if (instance == null) {
            instance = new ScoreManager();
        }
        return instance;
    }
    
    public void addScore(int points) {
        score += points;
        if (score > highScore) {
            highScore = score;
        }
    }
    
    public void enemyKilled() {
        enemiesKilled++;
        addScore(GameConstants.SCORE_ENEMY_KILL);
    }
    
    public void reset() {
        score = 0;
        enemiesKilled = 0;
    }
    
    public int getScore() {
        return score;
    }
    
    public int getHighScore() {
        return highScore;
    }
    
    public int getEnemiesKilled() {
        return enemiesKilled;
    }
}