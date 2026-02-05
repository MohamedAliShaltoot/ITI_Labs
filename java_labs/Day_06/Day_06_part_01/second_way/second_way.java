	import java.awt.event.*;
	import javax.swing.*;
	import java.awt.Graphics;
	import javax.swing.JPanel;
	import java.awt.*;

	class CounterAppPanelSecondWay extends JPanel  {
		
		private int counterX = 300;
		private int counterY = 200;
		private int counter = 0;
		private JButton incrementBtn, decrementBtn,resetBtn;
		
		class MyListener implements ActionListener{
            public void actionPerformed(ActionEvent e) {
               if(e.getSource()== incrementBtn){
				 counter++;  
			   }
			   else if(e.getSource()== decrementBtn){
				   counter--; 
			   }
			   else if(e.getSource()== resetBtn){
				    counter=0; 
			   }
                repaint(); 
            }
        }
		
		public CounterAppPanelSecondWay() {
			 incrementBtn = new JButton("Increment");
        styleButton(incrementBtn); 

        
        decrementBtn = new JButton("Decrement");
        styleButton(decrementBtn);
		
		resetBtn = new JButton("Reset");
        styleButton(resetBtn);

        // Add action listeners
		
		MyListener ml = new MyListener();
        incrementBtn.addActionListener(ml);

        decrementBtn.addActionListener(ml);
		
		 resetBtn.addActionListener(ml);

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


	class CounterAppSecondWay {
		public static void main(String[] args) {
			JFrame frame1 = new JFrame("CounterApp" );
			CounterAppPanelSecondWay p  = new CounterAppPanelSecondWay();
			frame1.setContentPane(p);

			frame1.setSize(500, 300);
			frame1.setLocation(100, 100);
			
			frame1.setVisible(true);
		   
		}
	}