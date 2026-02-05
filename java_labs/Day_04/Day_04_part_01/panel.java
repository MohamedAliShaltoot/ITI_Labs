import java.awt.Color;
import java.awt.Font;
//import java.awt.Toolkit; 
import java.awt.GraphicsEnvironment; 
import java.awt.Graphics;
import javax.swing.JPanel;

class MyPanel extends JPanel {
	
	private String[] fontNames;  
    
   
    private Font[] fonts;        
    
   
    public MyPanel() {
       
        GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
        fontNames = ge.getAvailableFontFamilyNames();
        
       
        fonts = new Font[fontNames.length];
        for (int i = 0; i < fontNames.length; i++) {
            fonts[i] = new Font(fontNames[i], Font.BOLD, 25);
        }
    }
	
	/*
    @Override
    public void paint(Graphics g) {
        g.setColor(Color.RED);
        
       // Toolkit toolkit = Toolkit.getDefaultToolkit();  
        
       // String[] fontNames = toolkit.getFontList();     
        
        for (int i = 0; i < fontNames.length; i++) {
            Font font = new Font(fontNames[i], Font.BOLD, 25);
            g.setFont(font);  
            g.drawString(fontNames[i], 200, 120+i*100);
        }
    }
	*/
	
	 @Override
    public void paint(Graphics g) {
        super.paint(g); 
        g.setColor(Color.RED);
        
       
        for (int i = 0; i < fontNames.length; i++) {
            g.setFont(fonts[i]); 
            g.drawString(fontNames[i], 200, 120 + i * 100);
        }
    }
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}