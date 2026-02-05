import javax.swing.JFrame;
import java.awt.Color;

import javax.swing.JPanel;


class PrintFonts{

public static void main(String [] args ){

  // Create a frame
        JFrame f = new JFrame();

       // MyPanel panel = new MyPanel("Hello Java.");
		MyPanel panel = new MyPanel();
		f.setContentPane(panel);
       // f.add(panel);
        f.setBackground(Color.CYAN);
        // Set the title and other parameters.
        f.setTitle("Hello Lab_04");
        f.setSize(500, 300);
        f.setVisible(true);



}






 
}

