import java.awt.Color;
import java.awt.Font;
import java.awt.Toolkit;
import java.awt.Graphics;
import javax.swing.JPanel;

class MyPanel extends JPanel {
    @Override
    public void paint(Graphics g) {
       
        // Left side 
        g.drawLine(100, 300, 150, 100);
        // Right side 
        g.drawLine(350, 100, 400, 300);
        
        
        g.setColor(Color.YELLOW);
        g.fillOval(150, 80, 200, 40);
        g.setColor(Color.BLACK);
        g.drawOval(150, 80, 200, 40);
        
        
        g.drawArc(100, 250, 300, 100, 180, 180);
        
        
        g.setColor(Color.YELLOW);
        // Left  oval 
        g.fillOval(130, 200, 50, 70);
        // Center  oval
        g.fillOval(200, 170, 100, 130);
        // Right  oval
        g.fillOval(320, 200, 50, 70);
        
        // Draw outlines for ovals
        g.setColor(Color.BLACK);
        g.drawOval(130, 200, 50, 70);
        g.drawOval(200, 170, 100, 130);
        g.drawOval(320, 200, 50, 70);
        
        // two lines forming a V
        g.drawLine(245, 350, 210, 450);
        g.drawLine(255, 350, 290, 450);
        
        // rectangle 
        g.setColor(Color.WHITE);
        g.fillRect(155, 450, 200, 20);
        g.setColor(Color.BLACK);
        g.drawRect(155, 450, 200, 20);
    }
}