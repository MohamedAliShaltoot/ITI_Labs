package labpart2;
import java.awt.Color;
import java.awt.Graphics;

import javax.swing.JPanel;


class MyPanel extends JPanel {
  String message;

  //  public MyPanel(String msg) {
     //   this.message = msg;
//}

    @Override
    public void paint(Graphics g) {
        g.drawString("Hello Java.", 100, 100);
}
}