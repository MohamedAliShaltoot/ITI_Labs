
import javax.swing.JFrame;
import java.awt.Color;



import javax.swing.JPanel;


class DateRepresentation{

public static void main(String [] args ){

  // Create a frame
        JFrame f = new JFrame();

       
		DateTimePanel panel = new DateTimePanel();
		f.setContentPane(panel);
       
        f.setBackground(Color.WHITE);
        
        f.setTitle("DateRepresentation");
        f.setSize(500, 300);
        f.setVisible(true);



}





}

