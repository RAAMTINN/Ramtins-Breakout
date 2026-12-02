package util;

public final class Constants {
    private Constants() {}

    public static final int CANVAS_WIDTH = 800;
    public static final int CANVAS_HEIGHT = 600;
    public static final int HUD_HEIGHT = 35;
    public static final int FPS = 60;
    public static final double TICK_DELAY_MS = 1000.0 / FPS;

    public static final int PADDLE_WIDTH = 100;
    public static final int PADDLE_HEIGHT = 15;
    public static final int PADDLE_Y = 545;
    public static final int PADDLE_SPEED = 8;
    public static final int PADDLE_START_X = (CANVAS_WIDTH - PADDLE_WIDTH) / 2;
    public static final int PADDLE_MAX_X = CANVAS_WIDTH - PADDLE_WIDTH;
    public static final double MAX_BOUNCE_ANGLE_DEG = 60.0;

    public static final int BALL_RADIUS = 8;
    public static final int BALL_DIAMETER = BALL_RADIUS * 2;
    public static final double BALL_BASE_SPEED = 6.0;

    public static final int BRICK_ROWS = 5;
    public static final int BRICK_COLS = 8;
    public static final int TOTAL_BRICKS = BRICK_ROWS * BRICK_COLS;
    public static final int BRICK_WIDTH = 85;
    public static final int BRICK_HEIGHT = 25;
    public static final int BRICK_GAP = 6;
    public static final int BRICK_OFFSET_X = 39;
    public static final int BRICK_OFFSET_Y = 60;
    public static final int BRICK_STEP_X = BRICK_WIDTH + BRICK_GAP; // 91
    public static final int BRICK_STEP_Y = BRICK_HEIGHT + BRICK_GAP; // 31
    public static final int BRICK_POINTS = 100;

    public static final int INITIAL_LIVES = 3;

    public static final String HIGH_SCORE_FILE = "highscore.txt";
}