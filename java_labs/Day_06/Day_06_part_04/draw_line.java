import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

class LineDrawingPanel extends JPanel {

    private int x1 = -1, y1 = -1, x2 = -1, y2 = -1;
    private boolean isDrawing = false;

   
    public LineDrawingPanel() {
        
        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                
                x1 = e.getX();
                y1 = e.getY();
                isDrawing = true;
            }

            @Override
            public void mouseReleased(MouseEvent e) {
               
                x2 = e.getX();
                y2 = e.getY();
                isDrawing = false; 
                repaint(); 
            }
			
			
        });

       
        addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) {
                if (isDrawing) {
                    
                    x2 = e.getX();
                    y2 = e.getY();
                    repaint(); 
                }
            }
        });
    }

   
    @Override
    public void paint(Graphics g) {
        super.paint(g);

        
        if (isDrawing) {
            g.setColor(Color.RED);
            g.drawLine(x1, y1, x2, y2);
        }

		else if (x1 != -1 && y1 != -1 && x2 != -1 && y2 != -1) {
           
            g.setColor(Color.BLACK); 
            g.drawLine(x1, y1, x2, y2); 
        }
		
    }
}

 class LineDrawingApp {
    public static void main(String[] args) {
    
        JFrame frame = new JFrame("Draw Line with Mouse");
        LineDrawingPanel panel = new LineDrawingPanel();
        frame.setContentPane(panel);

        frame.setSize(500, 500); 
        frame.setLocation(100, 100);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
        frame.setVisible(true); 
    }
}
