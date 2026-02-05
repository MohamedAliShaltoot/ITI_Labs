
import javax.swing.JFrame;
import java.awt.Color;



import javax.swing.JPanel;


class Apajora{

public static void main(String [] args ){

  // Create a frame
        JFrame f = new JFrame();

       
		MyPanel panel = new MyPanel();
		f.setContentPane(panel);
       
        f.setBackground(Color.WHITE);
        
        f.setTitle("Apajora");
        f.setSize(500, 300);
        f.setVisible(true);



}





}

