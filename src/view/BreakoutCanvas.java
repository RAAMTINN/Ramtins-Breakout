package view;

import acm.graphics.GOval;
import acm.graphics.GRect;
import acm.program.GraphicsProgram;
import model.Ball;
import model.Paddle;
import util.Constants;

import java.awt.Color;

public class BreakoutCanvas extends GraphicsProgram {
    private GRect paddleRect;
    private GOval ballOval;

    public void initCanvas() {
        this.setSize(Constants.CANVAS_WIDTH, Constants.CANVAS_HEIGHT);
        setBackground(new Color(20, 24, 35));
    }

    public void createEntitiesView(Paddle paddle, Ball ball) {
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

    public void render(Paddle paddle, Ball ball) {
        if (paddleRect != null) {
            paddleRect.setLocation(paddle.getX(), paddle.getY());
        }
        if (ballOval != null) {
            ballOval.setLocation(ball.getX(), ball.getY());
        }
    }
}