import java.awt.Color;
import java.awt.Graphics;
import javax.swing.JPanel;

class AnimationBallPanel extends JPanel implements Runnable {
    Thread th;
    private int xPos = 50;
    private int yPos = 50;
    private int ballSize = 40;
    
    
    private boolean isRight = true;  
    private boolean isUp = false;     
    
    private int speed = 5;
    
    public AnimationBallPanel() {
        th = new Thread(this);
        th.start();
    }
    
    public void paint(Graphics g) {
        super.paint(g);
        
        // Draw the ball
        g.setColor(Color.RED);
        g.fillOval(xPos, yPos, ballSize, ballSize);
    }
    
    public void run() {
        while(true) {
            try {
                // Check horizontal boundaries (width)
                if(xPos >= getWidth() - ballSize) {
                    isRight = false; 
                }
                if(xPos <= 0) {
                    isRight = true;  
                }
                
                // Check vertical boundaries (height)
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
                
                repaint();
                Thread.sleep(30);
                
            } catch(InterruptedException ie) {
                ie.printStackTrace();
            }
        }
    }
}