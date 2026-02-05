import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

class Line {
    int x1, y1, x2, y2;

    
    public Line(int x1, int y1, int x2, int y2) {
        this.x1 = x1;
        this.y1 = y1;
        this.x2 = x2;
        this.y2 = y2;
    }
}

class LineDrawingPanel extends JPanel {

    private Line[] lines; 
    private int lineCount = 0; 
    private int x1 = -1, y1 = -1, x2 = -1, y2 = -1;
    private boolean isDrawing = false; 
    private final int MAX_LINES = 3;
    public LineDrawingPanel() {
        lines = new Line[MAX_LINES]; 

        
        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
            
                if (lineCount < MAX_LINES) {
                    x1 = e.getX();
                    y1 = e.getY();
                    isDrawing = true; 
                }
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                if (lineCount < MAX_LINES) {
                    x2 = e.getX();
                    y2 = e.getY();
                    isDrawing = false; 

               
                    lines[lineCount] = new Line(x1, y1, x2, y2);
                    lineCount++; 
                    repaint(); 
                }
            }
        });

    
        addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) {
                if (isDrawing && lineCount < MAX_LINES) {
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

       
        for (int i = 0; i < lineCount; i++) {
            g.setColor(Color.BLACK);
            g.drawLine(lines[i].x1, lines[i].y1, lines[i].x2, lines[i].y2);
        }

        
        if (isDrawing) {
            g.setColor(Color.RED);
            g.drawLine(x1, y1, x2, y2);
        }
    }
}

 class LineDrawingApp {
    public static void main(String[] args) {
       
        JFrame frame = new JFrame("Draw Up to 3 Lines with Mouse");
        LineDrawingPanel panel = new LineDrawingPanel();
        frame.setContentPane(panel);

        frame.setSize(500, 500); 
        frame.setLocation(100, 100); 
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
        frame.setVisible(true); 
    }
}
