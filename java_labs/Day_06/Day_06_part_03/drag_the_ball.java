import java.awt.*;
import java.awt.event.*;
import javax.swing.*;


class DragBallPanel extends JPanel   {
    
    private int xPos = 100;
    private int yPos = 100;
    private int ballSize = 50;
  
     /*
	 class MyMouseListener implements MouseMotionListener {
		 
		  public void  mouseMoved(MouseEvent e){}
		 public void	mouseDragged(MouseEvent e){
			 
			 if(e.getX()+ballHeight <=getWidth()){
				 xPos= e.getX();
			 }
			 if(e.getY()+ballHeight <=getHeight()){
				 yPos= e.getY();
			 }
			
			repaint();
			 
		 }
	 }
	 */
	  
    public DragBallPanel() {
       addMouseMotionListener(new MouseMotionAdapter() {
		 
		 // public void  mouseMoved(MouseEvent e){}
		   @Override
            public void mouseDragged(MouseEvent e) {
                
                xPos = e.getX() - ballSize / 2;
                yPos = e.getY() - ballSize / 2;

              
                if (xPos < 0) xPos = 0;
                if (xPos + ballSize > getWidth()) xPos = getWidth() - ballSize;
                if (yPos < 0) yPos = 0;
                if (yPos + ballSize > getHeight()) yPos = getHeight() - ballSize;

                repaint(); 
            }
	 });
	   
        
    }
    
    public void paint(Graphics g) {
        super.paint(g);
       
         g.drawOval( xPos, yPos,ballSize,ballSize);
		  g.fillOval(xPos, yPos, ballSize, ballSize);
        
        
    }
      
}


class Game {
    public static void main(String[] args) {
        JFrame frame1 = new JFrame("DragBall" );
		DragBallPanel p  = new DragBallPanel();
		frame1.setContentPane(p);

        frame1.setSize(500, 300);
        frame1.setLocation(100, 100);
        frame1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame1.setVisible(true);
		
        p.requestFocusInWindow();
       
    }
}