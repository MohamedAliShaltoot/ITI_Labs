 import java.awt.Color;
import javax.swing.JPanel;
 import java.awt.Font;
import java.awt.Graphics;
import java.util.Date;
 
 
 class DateTimePanel extends JPanel implements Runnable {
    Thread th;
    
    public DateTimePanel() {
        th = new Thread(this);
        th.start();
    }
    
    public void paint(Graphics g) {
        super.paint(g);
        Date d = new Date();
        g.drawString(d.toString(), 50, 100);
    }
    
    public void run() {
        while(true) {
            try {
                repaint();
                Thread.sleep(1000);  //you'll need to catch an exception here
            } catch(InterruptedException ie) {
                ie.printStackTrace();
            }
        }
    }
}