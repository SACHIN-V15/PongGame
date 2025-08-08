import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class pongGame extends JPanel implements ActionListener, KeyListener {
   
    int ballX = 250, ballY = 150, ballXSpeed = 2, ballYSpeed = 2;
    int playerY = 100, computerY = 100;
    final int paddleWidth = 10, paddleHeight = 60;
    final int gameWidth = 500, gameHeight = 300;
    
    
    Timer timer;
    int playerScore = 0, computerScore = 0;

    public pongGame() {
        this.setPreferredSize(new Dimension(gameWidth, gameHeight));
        this.setBackground(Color.BLACK);
        this.setFocusable(true);
        this.addKeyListener(this);
        
        
        this.requestFocusInWindow();
        
        
        timer = new Timer(5, this);
        timer.start();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        
        g.setColor(Color.WHITE);
        g.fillOval(ballX, ballY, 15, 15);

        
        g.fillRect(10, playerY, paddleWidth, paddleHeight);

        
        g.fillRect(gameWidth - 10 - paddleWidth, computerY, paddleWidth, paddleHeight);

        
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Player: " + playerScore, 50, 20);
        g.drawString("Computer: " + computerScore, 300, 20);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        
        ballX += ballXSpeed;
        ballY += ballYSpeed;

        
        if (ballY <= 0 || ballY >= gameHeight - 15) {
            ballYSpeed *= -1;
        }

        
        
        if (ballX <= 10 + paddleWidth && ballY + 15 >= playerY && ballY <= playerY + paddleHeight) {
            ballXSpeed = Math.abs(ballXSpeed);
        }
        
        
                if (ballX >= gameWidth - 10 - paddleWidth - 15 && ballY + 15 >= computerY && ballY <= computerY + paddleHeight) {
            ballXSpeed = -Math.abs(ballXSpeed);
        }

        
        if (ballX < 0) {
            computerScore++;
            reset();
        } else if (ballX > gameWidth) {
            playerScore++;
            reset();
        }

        
        int computerCenter = computerY + paddleHeight / 2;
        int ballCenter = ballY + 7;
        
        if (ballCenter > computerCenter) {
            computerY += 2;
        } else if (ballCenter < computerCenter) {
            computerY -= 2;
        }

        
        computerY = Math.max(0, Math.min(computerY, gameHeight - paddleHeight));
        
        
        repaint();
    }

    public void reset() {
        ballX = gameWidth / 2;
        ballY = gameHeight / 2;
        ballXSpeed *= -1;
        ballYSpeed = 2; 
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();
        if (code == KeyEvent.VK_W) {
            playerY -= 10;
        }
        if (code == KeyEvent.VK_S) {
            playerY += 10;
        }
        
        playerY = Math.max(0, Math.min(playerY, gameHeight - paddleHeight));
    }

    @Override
    public void keyReleased(KeyEvent e) {}
    
    @Override
    public void keyTyped(KeyEvent e) {}

    public static void main(String[] args) {
        JFrame frame = new JFrame("PONG Game - Java");
        pongGame game = new pongGame();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setVisible(true);
    }
}