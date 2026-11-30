package view;

import acm.graphics.GLabel;
import acm.graphics.GOval;
import acm.graphics.GRect;
import acm.program.GraphicsProgram;
import model.Ball;
import model.Paddle;
import util.Constants;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Window;
import javax.swing.SwingUtilities;

public class BreakoutCanvas extends GraphicsProgram {
    // کتابخانه ACM به صورت خودکار این دو ثابت را برای تنظیم بوم داخلی می‌خواند
    public static final int APPLICATION_WIDTH = Constants.CANVAS_WIDTH;
    public static final int APPLICATION_HEIGHT = Constants.CANVAS_HEIGHT;

    private GRect paddleRect;
    private GOval ballOval;
    private GLabel hudLabel;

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

    public void createEntitiesView(Paddle paddle, Ball ball, int lives) {
        GRect hudBg = new GRect(0, 0, Constants.CANVAS_WIDTH, Constants.HUD_HEIGHT);
        hudBg.setFilled(true);
        hudBg.setFillColor(new Color(32, 38, 54));
        hudBg.setColor(new Color(60, 70, 95));
        add(hudBg);

        hudLabel = new GLabel("Lives: " + lives, 15, 23);
        hudLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        hudLabel.setColor(Color.WHITE);
        add(hudLabel);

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
    }

    public void render(Paddle paddle, Ball ball, int lives) {
        if (paddleRect != null) {
            paddleRect.setLocation(paddle.getX(), paddle.getY());
        }
        if (ballOval != null) {
            ballOval.setLocation(ball.getX(), ball.getY());
        }
        if (hudLabel != null) {
            hudLabel.setLabel("Lives: " + lives);
        }
    }
}