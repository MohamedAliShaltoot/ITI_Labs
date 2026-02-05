import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import javax.swing.JPanel;

class TextBannerPanel extends JPanel implements Runnable {
    Thread th;
    private String message = "How are you mohamed ?";
    private int xPos;
    
    public TextBannerPanel() {
        xPos = this.getWidth(); 
        th = new Thread(this);
        th.start();
    }
    
    public void paint(Graphics g) {
        super.paint(g);
 
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.setColor(Color.RED);  
        g.drawString(message, xPos, 100);
    }
    
    public void run() {
        while(true) {
            try {
                
                xPos -= 5;
                
                
                if(xPos < -250) {
                    xPos = getWidth();
                }
                
                repaint();
                Thread.sleep(50); 
            } catch(InterruptedException ie) {
                ie.printStackTrace();
            }
        }
    }
}