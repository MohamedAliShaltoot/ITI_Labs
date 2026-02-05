import java.awt.*;
import java.awt.event.*;
import javax.swing.*;


class WordMovingPanel extends JPanel   {
   
    private int xPos = 300;
    private int yPos = 200;
    private int speed = 5;
     
    public WordMovingPanel() {
        setFocusable(true);
	   
      addKeyListener(new  KeyListener() {
        @Override
        public void keyPressed(KeyEvent e) {
            int key = e.getKeyCode();

            if (key == KeyEvent.VK_RIGHT) {
                if (xPos + speed < getWidth()) {  
                    xPos += speed;
                }
            } else if (key == KeyEvent.VK_LEFT) {
                if (xPos - speed > 0) {  
                    xPos -= speed;
                }
            } else if (key == KeyEvent.VK_UP) {
                if (yPos - speed > 0) {  
                    yPos -= speed;
                }
            } else if (key == KeyEvent.VK_DOWN) {
                if (yPos + speed < getHeight()) { 
                    yPos += speed;
                }
            }
			
			else if (key == KeyEvent.VK_DOWN && key == KeyEvent.VK_RIGHT ) {
                if (yPos + speed < getHeight() && xPos + speed < getWidth() ) { 
                    yPos += speed;
					 xPos += speed;
                }
            }
            repaint(); 
        }

        @Override
        public void keyReleased(KeyEvent e) {}

        @Override
        public void keyTyped(KeyEvent e) {}
    }); 
        
    }
    
    public void paint(Graphics g) {
        super.paint(g);
        
         g.drawString("Java" , xPos, yPos);
        
        
    }
      
}


class Game {
    public static void main(String[] args) {
        JFrame frame1 = new JFrame("WordMoving" );
		WordMovingPanel p  = new WordMovingPanel();
		frame1.setContentPane(p);

        frame1.setSize(500, 300);
        frame1.setLocation(100, 100);
        frame1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame1.setVisible(true);
		
        p.requestFocusInWindow();
       
    }
}