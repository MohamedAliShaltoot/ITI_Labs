
import javax.swing.JFrame;
import java.awt.Color;



import javax.swing.JPanel;


class MovingText{

public static void main(String [] args ){

  // Create a frame
        JFrame f = new JFrame();

       
		TextBannerPanel panel = new TextBannerPanel();
		f.setContentPane(panel);
       
        f.setBackground(Color.WHITE);
        
        f.setTitle("MovingText");
        f.setSize(500, 300);
        f.setVisible(true);



}





}

