 package labpart2;
import javax.swing.JFrame;
import java.awt.Color;
import java.awt.Graphics;

import javax.swing.JPanel;

class HelloWorld{

public static void main(String [] args ){

  // Create a frame
        JFrame f = new JFrame();

       // MyPanel panel = new MyPanel("Hello Java.");
		MyPanel panel = new MyPanel();
		f.setContentane(panel);
       // f.add(panel);
        f.setBackground(Color.CYAN);
        // Set the title and other parameters.
        f.setTitle("Hello Lab_02");
        f.setSize(500, 300);
        f.setVisible(true);



}


}

