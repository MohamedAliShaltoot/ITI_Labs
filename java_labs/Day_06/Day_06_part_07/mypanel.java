import java.awt.Color;
import java.awt.Graphics;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class AnimationBallPanel extends JPanel implements Runnable {
    Thread th;
    private int xPos = 50;
    private int yPos = 50;
    private int ballSize = 40;
    private boolean isRight = true;
    private boolean isUp = false;
    private int speed = 5;
    
    private JButton startButton;
    private JButton pauseButton;
    
    private boolean isStarted = false;  
    private boolean isPaused = false;   

    public AnimationBallPanel() {
        startButton = new JButton("Start");
        startButton.setBounds(50, 10, 100, 30);
        startButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (!isStarted) {
                
                    startBallMovement();
                    isStarted = true;
                } else if (isPaused) {
                 
                    resumeBallMovement();
                    isPaused = false;
                }
            }
        });

        pauseButton = new JButton("Pause");
        pauseButton.setBounds(160, 10, 100, 30);
        pauseButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
           
                pauseBallMovement();
                isPaused = true;
            }
        });

        setLayout(null);
        add(startButton);
        add(pauseButton);
        
        th = new Thread(this); 
    }

    public void paint(Graphics g) {
        super.paint(g);
        g.setColor(Color.RED);
        g.fillOval(xPos, yPos, ballSize, ballSize);
    }

    private void startBallMovement() {
        th = new Thread(this);
        th.start();
    }

    private void pauseBallMovement() {
        try {
            th.suspend(); 
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void resumeBallMovement() {
        try {
            th.resume(); 
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void run() {
        while (true) {
            try {
                if (xPos >= getWidth() - ballSize) {
                    isRight = false;
                }
                if (xPos <= 0) {
                    isRight = true;
                }

                if (yPos >= getHeight() - ballSize) {
                    isUp = true;
                }
                if (yPos <= 0) {
                    isUp = false;
                }

                if (isRight) {
                    xPos += speed;
                } else {
                    xPos -= speed;
                }

                if (isUp) {
                    yPos -= speed;
                } else {
                    yPos += speed;
                }

                repaint();
                Thread.sleep(30); 

            } catch (InterruptedException ie) {
                ie.printStackTrace();
            }
        }
    }
}

class BallAnimationApp {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Ball Animation");
        AnimationBallPanel panel = new AnimationBallPanel();
        frame.setContentPane(panel);

        frame.setSize(500, 500);
        frame.setLocation(100, 100);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
