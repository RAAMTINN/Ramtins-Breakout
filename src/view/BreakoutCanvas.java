package view;

import acm.graphics.GLabel;
import acm.graphics.GOval;
import acm.graphics.GRect;
import acm.program.GraphicsProgram;
import model.Ball;
import model.Brick;
import model.GameState;
import model.Paddle;
import util.Constants;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Window;
import java.util.ArrayList;
import java.util.List;
import javax.swing.SwingUtilities;

public class BreakoutCanvas extends GraphicsProgram {
    public static final int APPLICATION_WIDTH = Constants.CANVAS_WIDTH;
    public static final int APPLICATION_HEIGHT = Constants.CANVAS_HEIGHT;

    private static final Color[] ROW_COLORS = {
            new Color(231, 76, 60),
            new Color(230, 126, 34),
            new Color(241, 196, 15),
            new Color(46, 204, 113),
            new Color(52, 152, 219)
    };

    private static final Color DAMAGED_BRICK_COLOR = new Color(140, 40, 35);

    private GRect paddleRect;
    private GOval ballOval;
    private GLabel hudLabel;
    private GLabel statusLabel;
    private final List<GRect> brickRects = new ArrayList<>();

    public void initCanvas() {
        setBackground(new Color(20, 24, 35));
        resizeToExactCanvas();
    }

    public void resizeToExactCanvas() {
        getGCanvas().setPreferredSize(new Dimension(Constants.CANVAS_WIDTH, Constants.CANVAS_HEIGHT));
        getGCanvas().setSize(Constants.CANVAS_WIDTH, Constants.CANVAS_HEIGHT);
        Window window = SwingUtilities.getWindowAncestor(this);
        if (window != null) {
            window.pack();
        }
    }

    public void createEntitiesView(Paddle paddle, Ball ball, List<Brick> bricks,
                                   int lives, int score, int highScore, String storageMode) {
        GRect hudBg = new GRect(0, 0, Constants.CANVAS_WIDTH, Constants.HUD_HEIGHT);
        hudBg.setFilled(true);
        hudBg.setFillColor(new Color(32, 38, 54));
        hudBg.setColor(new Color(60, 70, 95));
        add(hudBg);

        hudLabel = new GLabel(formatHudText(lives, score, highScore, storageMode), 15, 23);
        hudLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        hudLabel.setColor(Color.WHITE);
        add(hudLabel);

        brickRects.clear();
        for (Brick brick : bricks) {
            GRect rect = new GRect(brick.getX(), brick.getY(), brick.getWidth(), brick.getHeight());
            rect.setFilled(true);
            rect.setFillColor(ROW_COLORS[brick.getRow() % ROW_COLORS.length]);
            rect.setColor(brick.getRow() == 0 ? Color.WHITE : new Color(20, 24, 35));
            add(rect);
            brickRects.add(rect);
        }

        paddleRect = new GRect(paddle.getX(), paddle.getY(), paddle.getWidth(), paddle.getHeight());
        paddleRect.setFilled(true);
        paddleRect.setFillColor(new Color(0, 200, 255));
        paddleRect.setColor(Color.WHITE);
        add(paddleRect);

        ballOval = new GOval(ball.getX(), ball.getY(), ball.getDiameter(), ball.getDiameter());
        ballOval.setFilled(true);
        ballOval.setFillColor(new Color(255, 215, 0));
        ballOval.setColor(Color.WHITE);
        add(ballOval);

        statusLabel = new GLabel("");
        statusLabel.setFont(new Font("SansSerif", Font.BOLD, 24));
        statusLabel.setColor(Color.WHITE);
        add(statusLabel);
    }

    public void render(Paddle paddle, Ball ball, List<Brick> bricks,
                       int lives, int score, int highScore, String storageMode, GameState state) {
        if (paddleRect != null) {
            paddleRect.setLocation(paddle.getX(), paddle.getY());
        }
        if (ballOval != null) {
            ballOval.setLocation(ball.getX(), ball.getY());
        }
        for (int i = 0; i < bricks.size(); i++) {
            Brick brick = bricks.get(i);
            GRect rect = brickRects.get(i);
            rect.setVisible(!brick.isDestroyed());

            if (!brick.isDestroyed()) {
                if (brick.isDamaged()) {
                    rect.setFillColor(DAMAGED_BRICK_COLOR);
                    rect.setColor(Color.LIGHT_GRAY);
                } else {
                    rect.setFillColor(ROW_COLORS[brick.getRow() % ROW_COLORS.length]);
                    rect.setColor(brick.getRow() == 0 ? Color.WHITE : new Color(20, 24, 35));
                }
            }
        }
        if (hudLabel != null) {
            hudLabel.setLabel(formatHudText(lives, score, highScore, storageMode));
        }
        updateStatusMessage(state, score);
    }

    private String formatHudText(int lives, int score, int highScore, String storageMode) {
        return String.format("Lives: %d  |  Score: %d  |  High: %d  |  Storage [M]: %s",
                lives, score, highScore, storageMode);
    }
    private void updateStatusMessage(GameState state, int score) {
        if (statusLabel == null) return;

        switch (state) {
            case READY:
                statusLabel.setColor(new Color(200, 220, 255));
                setCenteredStatus("Press SPACE to Launch");
                break;
            case PAUSED:
                statusLabel.setColor(new Color(241, 196, 15));
                setCenteredStatus("PAUSED - Press P to Resume");
                break;
            case GAME_OVER:
                statusLabel.setColor(new Color(231, 76, 60));
                setCenteredStatus("GAME OVER! Score: " + score + " | Press R to Restart");
                break;
            case VICTORY:
                statusLabel.setColor(new Color(46, 204, 113));
                setCenteredStatus("VICTORY! Score: " + score + " | Press R to Play Again");
                break;
            case RUNNING:
            default:
                statusLabel.setVisible(false);
                break;
        }
    }

    private void setCenteredStatus(String text) {
        statusLabel.setLabel(text);
        double x = (Constants.CANVAS_WIDTH - statusLabel.getWidth()) / 2.0;
        double y = (Constants.CANVAS_HEIGHT / 2.0) + 40;
        statusLabel.setLocation(x, y);
        statusLabel.setVisible(true);
    }

    private String formatHudText(int lives, int score, int highScore) {
        return String.format("Lives: %d    |    Score: %d    |    High Score: %d", lives, score, highScore);
    }
}