	import java.awt.*;
	import javax.swing.*;


	class AnimationBallPanel extends JPanel implements Runnable {
		Thread th;
		private int xPos = 300;
		private int yPos = 200;
		private int ballSize = 70;
		
		// Boolean variables to track ball direction
		private boolean isRight = true;
		private boolean isUp = false;
		
		
		public AnimationBallPanel() {
		   AnimationBallPanel p = this;
			th = new Thread(p);
			th.start();
		}
		
		public void paint(Graphics g) {
			super.paint(g); // to call the JPanel parent to clean the screen and repaint the paint method again.
		
			// Draw the ball
			g.setColor(Color.RED);
			g.fillOval(xPos, yPos, ballSize, ballSize);
		  
		}
		
		public void run() {
			
			while(true){
				// right
					if(isRight){
						if(xPos>getWidth()-ballSize){
							xPos=getWidth()-20;
							isRight=false;
						}
						
						else{
						
							xPos+=20;
							isRight=true;
				}
						
					
				} 
				
				// left
				 if(!isRight){
						if(xPos<=0){
							xPos+=20;
							isRight=true;
						} else{
						
							xPos-=20;
							isRight=false;
						}
						}
						
						
						// down
						 if(!isUp){
						if(yPos>getHeight()-ballSize){
							yPos-=20;
							isUp=true;
						} else{
						
							yPos+=20;
							isUp=false;
						}
						}
						// up
						if(isUp){
						if(yPos<=0){
							yPos+=20;
							isUp=false;
						} else{
						
							yPos-=20;
							isUp=true;
						}
						}
						
							try{
					Thread.sleep(100);
					repaint();
				}  catch(InterruptedException e){
					e.printStackTrace();
					
				}
					
			}
		   
		}
			
		
	}


	class Game {
		public static void main(String[] args) {
			JFrame frame1 = new JFrame("AnimationBall" );
			AnimationBallPanel p  = new AnimationBallPanel();
			frame1.setContentPane(p);

			frame1.setSize(500, 300);
			frame1.setLocation(100, 100);
			//frame1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
			frame1.setVisible(true);
		   
		}
	}