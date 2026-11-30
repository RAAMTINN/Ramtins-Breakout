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

    public static final int INITIAL_LIVES = 3;
}