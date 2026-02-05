import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.util.ArrayList;

class Line {
    int x1, y1, x2, y2;

    // Constructor for a line
    public Line(int x1, int y1, int x2, int y2) {
        this.x1 = x1;
        this.y1 = y1;
        this.x2 = x2;
        this.y2 = y2;
    }
}

class LineDrawingPanel extends JPanel {

    private ArrayList<Line> lines; 
    private int x1 = -1, y1 = -1, x2 = -1, y2 = -1; 
    private boolean isDrawing = false;

    public LineDrawingPanel() {
        lines = new ArrayList<>();

       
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

               
                lines.add(new Line(x1, y1, x2, y2));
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

      
        for (Line line : lines) {
            g.setColor(Color.BLACK);
            g.drawLine(line.x1, line.y1, line.x2, line.y2);
        }

        
        if (isDrawing) {
            g.setColor(Color.RED); 
            g.drawLine(x1, y1, x2, y2);
        }
    }
}

 class LineDrawingApp {
    public static void main(String[] args) {
        
        JFrame frame = new JFrame("Draw Multiple Lines with Mouse");
        LineDrawingPanel panel = new LineDrawingPanel();
        frame.setContentPane(panel);

        frame.setSize(500, 500); 
        frame.setLocation(100, 100); 
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
        frame.setVisible(true);
    }
}
