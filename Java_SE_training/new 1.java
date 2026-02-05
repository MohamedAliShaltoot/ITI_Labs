import java.awt.*;
import java.awt.event.*;
import javax.swing.*;


class AnimationBallPanel extends JPanel implements Runnable, KeyListener {
    Thread th;
    private int xPos = 300;
    private int yPos = 200;
    private int ballSize = 20;
    
    // Boolean variables to track ball direction
    private boolean isRight = true;
    private boolean isUp = false;
    
    private int speed = 5;
    
    // Paddles 
    private int paddleWidth = 15;
    private int paddleHeight = 100;
    private int leftPaddleY = 200;
    private int rightPaddleY = 200;
    private int paddleSpeed = 20;
    
    // Score
    private int leftScore = 0;
    private int rightScore = 0;
    
    // Game state
    private boolean gameOver = false;
    
    public AnimationBallPanel() {
        setFocusable(true);
        addKeyListener(this);
        th = new Thread(this);
        th.start();
    }
    
    public void paint(Graphics g) {
        super.paint(g);
        
        // left paddle 
        g.setColor(Color.BLUE);
        g.fillRect(10, leftPaddleY, paddleWidth, paddleHeight);
        
        //  right paddle 
        g.setColor(Color.GREEN);
        g.fillRect(getWidth() - 25, rightPaddleY, paddleWidth, paddleHeight);
        
        // Draw the ball
        g.setColor(Color.RED);
        g.fillOval(xPos, yPos, ballSize, ballSize);
        
        // Draw score
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 30));
        g.drawString("Left: " + leftScore, 100, 50);
        g.drawString("Right: " + rightScore, getWidth() - 200, 50);
        
        // Draw controls hint
        g.setFont(new Font("Arial", Font.PLAIN, 14));
        g.drawString("Left: W/S", 50, getHeight() - 20);
        g.drawString("Right: UP/DOWN", getWidth() - 150, getHeight() - 20);
        
        if(gameOver) {
            g.setColor(Color.RED);
            g.setFont(new Font("Arial", Font.BOLD, 40));
            g.drawString("Press SPACE to restart", getWidth()/2 - 200, getHeight()/2);
        }
    }
    
    public void run() {
        while(true) {
            try {
                if(!gameOver) {
                    // if ball hits left paddle
                    if(xPos <= 25 && yPos + ballSize >= leftPaddleY && yPos <= leftPaddleY + paddleHeight) {
                        isRight = true;  
                    }
                    
                    // if ball hits right paddle
                    if(xPos >= getWidth() - 45 && yPos + ballSize >= rightPaddleY && yPos <= rightPaddleY + paddleHeight) {
                        isRight = false;  
                    }
                    
                    // Check if ball goes out on left side 
                    if(xPos <= 0) {
                        rightScore++;
                        resetBall();
                    }
                    
                    // Check if ball goes out on right side 
                    if(xPos >= getWidth() - ballSize) {
                        leftScore++;
                        resetBall();
                    }
                    
                    // Check vertical boundaries (top and bottom)
                    if(yPos >= getHeight() - ballSize) {
                        isUp = true;
                    }
                    if(yPos <= 0) {
                        isUp = false;
                    }
                    
                    // Move horizontally
                    if(isRight) {
                        xPos += speed;
                    } else {
                        xPos -= speed;
                    }
                    
                    // Move vertically
                    if(isUp) {
                        yPos -= speed;
                    } else {
                        yPos += speed;
                    }
                }
                
                repaint();
                Thread.sleep(30);
                
            } catch(InterruptedException ie) {
                ie.printStackTrace();
            }
        }
    }
    
    // Reset ball to center
    private void resetBall() {
        xPos = getWidth() / 2;
        yPos = getHeight() / 2;
        // Random direction
        isRight = Math.random() > 0.5;
        isUp = Math.random() > 0.5;
        
        // Pause for a moment
        try {
            Thread.sleep(1000);
        } catch(InterruptedException e) {
            e.printStackTrace();
        }
    }
    
    // Restart game
    private void restartGame() {
        leftScore = 0;
        rightScore = 0;
        gameOver = false;
        resetBall();
    }
    
    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();
        
        // Left paddle controls (W and S)
        if(key == KeyEvent.VK_W) {
            if(leftPaddleY > 0) {
                leftPaddleY -= paddleSpeed;
            }
        }
        if(key == KeyEvent.VK_S) {
            if(leftPaddleY < getHeight() - paddleHeight) {
                leftPaddleY += paddleSpeed;
            }
        }
        
        // Right paddle controls (UP and DOWN arrows)
        if(key == KeyEvent.VK_UP) {
            if(rightPaddleY > 0) {
                rightPaddleY -= paddleSpeed;
            }
        }
        if(key == KeyEvent.VK_DOWN) {
            if(rightPaddleY < getHeight() - paddleHeight) {
                rightPaddleY += paddleSpeed;
            }
        }
        
        
    }
    
    @Override
    public void keyReleased(KeyEvent e) {}
    
    @Override
    public void keyTyped(KeyEvent e) {}
}


class Game {
    public static void main(String[] args) {
        JFrame frame1 = new JFrame("Ball Hitter" );
		AnimationBallPanel p  = new AnimationBallPanel();
		frame1.setContentPane(p);

        frame1.setSize(500, 300);
        frame1.setLocation(100, 100);
        frame1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame1.setVisible(true);
       
    }
}