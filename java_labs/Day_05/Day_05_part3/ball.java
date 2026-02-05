
import javax.swing.JFrame;
import java.awt.Color;



import javax.swing.JPanel;


class AnimationBall{

public static void main(String [] args ){

  // Create a frame
        JFrame f = new JFrame();

       
		AnimationBallPanel panel = new AnimationBallPanel();
		f.setContentPane(panel);
       
        f.setBackground(Color.WHITE);
        
        f.setTitle("AnimationBall");
        f.setSize(500, 300);
        f.setVisible(true);



}





}

