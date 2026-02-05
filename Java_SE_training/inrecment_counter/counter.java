	import java.awt.event.*;
	import javax.swing.*;
	import java.awt.Graphics;
	import javax.swing.JPanel;
	import java.awt.*;

	class CounterAppPanel extends JPanel  {
		Thread th;
		private int counterX = 300;
		private int counterY = 200;
		private int counter = 0;
		private JButton incrementBtn, decrementBtn,resetBtn;
		
		
		
		public CounterAppPanel() {
			 incrementBtn = new JButton("Increment");
        styleButton(incrementBtn); 

        
        decrementBtn = new JButton("Decrement");
        styleButton(decrementBtn);
		
		resetBtn = new JButton("Reset");
        styleButton(resetBtn);

        // Add action listeners
        incrementBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                counter++; // Increment counter
                repaint();  
            }
        });

        decrementBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                counter--; // Decrement counter
                repaint();  
            }
        });
		
		 resetBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                counter=0; // reset counter
                repaint(); 
            }
        });

        // Add the buttons to the panel
        add(incrementBtn);
        add(decrementBtn);
        add(resetBtn);
		  
		}
		 private void styleButton(JButton button) {
        button.setForeground(Color.WHITE);
        button.setBackground(new Color(52, 152, 219));
        button.setFocusPainted(false); 
        button.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 1)); 
        button.setFont(new Font("Arial", Font.ROMAN_BASELINE, 16)); 
        
    }
		public void paint(Graphics g) {
			super.paint(g); 
		
			
			g.drawString("Counter is "+counter,counterX,counterY);
		  
		}
		}


	class CounterApp {
		public static void main(String[] args) {
			JFrame frame1 = new JFrame("CounterApp" );
			CounterAppPanel p  = new CounterAppPanel();
			frame1.setContentPane(p);

			frame1.setSize(500, 300);
			frame1.setLocation(100, 100);
			
			frame1.setVisible(true);
		   
		}
	}