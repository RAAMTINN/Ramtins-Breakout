package view;

import acm.graphics.GRect;
import acm.program.GraphicsProgram;
import model.Paddle;
import util.Constants;

import java.awt.Color;

public class BreakoutCanvas extends GraphicsProgram {
    private GRect paddleRect;

    public void initCanvas() {
        paddleRect.setSize(Constants.CANVAS_WIDTH, Constants.CANVAS_HEIGHT);
        setBackground(new Color(20, 24, 35));
    }

    public void createPaddleView(Paddle paddle) {
        paddleRect = new GRect(paddle.getX(), paddle.getY(), paddle.getWidth(), paddle.getHeight());
        paddleRect.setFilled(true);
        paddleRect.setFillColor(new Color(0, 200, 255));
        paddleRect.setColor(Color.WHITE);
        add(paddleRect);
    }

    public void render(Paddle paddle) {
        if (paddleRect != null) {
            paddleRect.setLocation(paddle.getX(), paddle.getY());
        }
    }
}