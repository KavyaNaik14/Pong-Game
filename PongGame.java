import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class PongGame extends JPanel implements KeyListener, ActionListener {
    private int paddle1Y = 150, paddle2Y = 150;
    private final int paddleWidth = 10, paddleHeight = 60;
    private int ballX = 250, ballY = 150, ballDiameter = 15;
    private int ballXSpeed = 2, ballYSpeed = 2;
    private Timer timer;
    private int player1Score = 0, player2Score = 0;

    public PongGame() {
        setFocusable(true);
        addKeyListener(this);
        timer = new Timer(5, this);
        timer.start();
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Background
        g.setColor(Color.BLACK);
        g.fillRect(0, 0, getWidth(), getHeight());

        // Paddles
        g.setColor(Color.WHITE);
        g.fillRect(20, paddle1Y, paddleWidth, paddleHeight);
        g.fillRect(getWidth() - 30, paddle2Y, paddleWidth, paddleHeight);

        // Ball
        g.fillOval(ballX, ballY, ballDiameter, ballDiameter);

        // Score
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString(player1Score + " : " + player2Score, getWidth() / 2 - 20, 20);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // Ball movement
        ballX += ballXSpeed;
        ballY += ballYSpeed;

        // Bounce top and bottom
        if (ballY <= 0 || ballY >= getHeight() - ballDiameter) {
            ballYSpeed = -ballYSpeed;
        }

        // Bounce paddles
        if (ballX <= 30 && ballY + ballDiameter >= paddle1Y && ballY <= paddle1Y + paddleHeight) {
            ballXSpeed = -ballXSpeed;
        }
        if (ballX >= getWidth() - 45 && ballY + ballDiameter >= paddle2Y && ballY <= paddle2Y + paddleHeight) {
            ballXSpeed = -ballXSpeed;
        }

        // Scoring
        if (ballX < 0) {
            player2Score++;
            resetBall();
        }
        if (ballX > getWidth()) {
            player1Score++;
            resetBall();
        }

        repaint();
    }

    private void resetBall() {
        ballX = getWidth() / 2;
        ballY = getHeight() / 2;
        ballXSpeed = -ballXSpeed;
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();

        // Player 1 controls (W, S)
        if (key == KeyEvent.VK_W && paddle1Y > 0) {
            paddle1Y -= 15;
        }
        if (key == KeyEvent.VK_S && paddle1Y < getHeight() - paddleHeight) {
            paddle1Y += 15;
        }

        // Player 2 controls (Up, Down arrows)
        if (key == KeyEvent.VK_UP && paddle2Y > 0) {
            paddle2Y -= 15;
        }
        if (key == KeyEvent.VK_DOWN && paddle2Y < getHeight() - paddleHeight) {
            paddle2Y += 15;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {}
    @Override
    public void keyTyped(KeyEvent e) {}

    public static void main(String[] args) {
        JFrame frame = new JFrame("Pong Game");
        PongGame pong = new PongGame();
        frame.add(pong);
        frame.setSize(600, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
