import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.util.ArrayList;

class Player {
    int x, y;
    int width = 25;
    int height = 35;
    Color color;
    boolean isDragging = false;
    boolean isAI = false;
    int homeX, homeY; // المركز الأصلي للاعب
    
    public Player(int x, int y, Color color, boolean isAI) {
        this.x = x;
        this.y = y;
        this.homeX = x;
        this.homeY = y;
        this.color = color;
        this.isAI = isAI;
    }
    
    public boolean contains(int px, int py) {
        return px >= x - 10 && px <= x + width + 10 && py >= y - 10 && py <= y + height + 20;
    }
    
    public void draw(Graphics2D g2d) {
        // Body (rectangle)
        g2d.setColor(color);
        g2d.fillRect(x, y + 8, width, height);
        g2d.setColor(Color.BLACK);
        g2d.drawRect(x, y + 8, width, height);
        
        // Head (circle)
        g2d.setColor(color.brighter());
        g2d.fillOval(x + 5, y, 15, 15);
        g2d.setColor(Color.BLACK);
        g2d.drawOval(x + 5, y, 15, 15);
        
        // Arms (left and right)
        g2d.setColor(color);
        g2d.fillRect(x - 8, y + 12, 8, 15);
        g2d.setColor(Color.BLACK);
        g2d.drawRect(x - 8, y + 12, 8, 15);
        
        g2d.setColor(color);
        g2d.fillRect(x + width, y + 12, 8, 15);
        g2d.setColor(Color.BLACK);
        g2d.drawRect(x + width, y + 12, 8, 15);
        
        // Legs (left and right)
        g2d.setColor(color.darker());
        g2d.fillRect(x + 3, y + height + 8, 8, 12);
        g2d.setColor(Color.BLACK);
        g2d.drawRect(x + 3, y + height + 8, 8, 12);
        
        g2d.setColor(color.darker());
        g2d.fillRect(x + 14, y + height + 8, 8, 12);
        g2d.setColor(Color.BLACK);
        g2d.drawRect(x + 14, y + height + 8, 8, 12);
    }
    
    public int getCenterX() {
        return x + width / 2;
    }
    
    public int getCenterY() {
        return y + height / 2;
    }
}

class SoccerPanel extends JPanel implements Runnable, MouseListener, MouseMotionListener {
    Thread th;
    private int ballX = 400;
    private int ballY = 300;
    private int ballSize = 20;
    private double ballSpeedX = 0;
    private double ballSpeedY = 0;
    private double friction = 0.98;
    
    // Goals
    private int goalWidth = 150;
    private int goalHeight = 25;
    
    // Score
    private int playerScore = 0;  // الفريق الأخضر (اللاعب)
    private int aiScore = 0;      // الفريق الأزرق (الكمبيوتر)
    
    // Players
    private ArrayList<Player> aiTeam = new ArrayList<>();      // الفريق الأزرق (AI)
    private ArrayList<Player> playerTeam = new ArrayList<>();  // الفريق الأخضر (اللاعب)
    private Player draggedPlayer = null;
    private int dragOffsetX, dragOffsetY;
    
    // Game state
    private long lastGoalTime = 0;
    private String lastGoalMessage = "";
    private int gameTime = 0; // بالثواني
    
    // Particle effects for celebration
    private ArrayList<Particle> particles = new ArrayList<>();
    
    public SoccerPanel() {
        setFocusable(true);
        addMouseListener(this);
        addMouseMotionListener(this);
        
        // Create AI team (Blue) - 11 players - في الأعلى
        Color aiColor = new Color(0, 100, 200);
        aiTeam.add(new Player(375, 40, aiColor, true));  // حارس
        
        for(int i = 0; i < 4; i++) {
            aiTeam.add(new Player(150 + i * 120, 120, aiColor, true));  // دفاع
        }
        
        for(int i = 0; i < 4; i++) {
            aiTeam.add(new Player(150 + i * 120, 200, aiColor, true));  // وسط
        }
        
        aiTeam.add(new Player(250, 280, aiColor, true));  // هجوم
        aiTeam.add(new Player(400, 280, aiColor, true));
        
        // Create Player team (Green) - 11 players - في الأسفل
        Color playerColor = new Color(0, 180, 0);
        playerTeam.add(new Player(375, 560, playerColor, false));  // حارس
        
        for(int i = 0; i < 4; i++) {
            playerTeam.add(new Player(150 + i * 120, 480, playerColor, false));  // دفاع
        }
        
        for(int i = 0; i < 4; i++) {
            playerTeam.add(new Player(150 + i * 120, 400, playerColor, false));  // وسط
        }
        
        playerTeam.add(new Player(250, 320, playerColor, false));  // هجوم
        playerTeam.add(new Player(400, 320, playerColor, false));
        
        th = new Thread(this);
        th.start();
    }
    
    public void paint(Graphics g) {
        super.paint(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // Draw grass background with stripes
        for(int i = 0; i < getHeight(); i += 40) {
            if((i / 40) % 2 == 0) {
                g2d.setColor(new Color(34, 139, 34));
            } else {
                g2d.setColor(new Color(40, 150, 40));
            }
            g2d.fillRect(0, i, getWidth(), 40);
        }
        
        // Draw center line
        g2d.setColor(Color.WHITE);
        g2d.setStroke(new BasicStroke(3));
        g2d.drawLine(0, getHeight()/2, getWidth(), getHeight()/2);
        
        // Draw center circle
        int circleSize = 120;
        g2d.drawOval(getWidth()/2 - circleSize/2, getHeight()/2 - circleSize/2, circleSize, circleSize);
        g2d.fillOval(getWidth()/2 - 5, getHeight()/2 - 5, 10, 10);
        
        // Draw penalty areas
        g2d.setStroke(new BasicStroke(2));
        g2d.drawRect(getWidth()/2 - 100, 0, 200, 80);
        g2d.drawRect(getWidth()/2 - 100, getHeight() - 80, 200, 80);
        
        // Draw top goal
        g2d.setColor(Color.WHITE);
        g2d.fillRect(getWidth()/2 - goalWidth/2, 0, goalWidth, goalHeight);
        g2d.setColor(Color.BLACK);
        g2d.setStroke(new BasicStroke(3));
        g2d.drawRect(getWidth()/2 - goalWidth/2, 0, goalWidth, goalHeight);
        
        // Goal net
        g2d.setStroke(new BasicStroke(1));
        for(int i = 0; i < goalWidth; i += 15) {
            g2d.drawLine(getWidth()/2 - goalWidth/2 + i, 0, getWidth()/2 - goalWidth/2 + i, goalHeight);
        }
        
        // Draw bottom goal
        g2d.setColor(Color.WHITE);
        g2d.fillRect(getWidth()/2 - goalWidth/2, getHeight() - goalHeight, goalWidth, goalHeight);
        g2d.setColor(Color.BLACK);
        g2d.setStroke(new BasicStroke(3));
        g2d.drawRect(getWidth()/2 - goalWidth/2, getHeight() - goalHeight, goalWidth, goalHeight);
        
        g2d.setStroke(new BasicStroke(1));
        for(int i = 0; i < goalWidth; i += 15) {
            g2d.drawLine(getWidth()/2 - goalWidth/2 + i, getHeight() - goalHeight, getWidth()/2 - goalWidth/2 + i, getHeight());
        }
        
        // Draw players
        for(Player p : aiTeam) {
            p.draw(g2d);
        }
        for(Player p : playerTeam) {
            p.draw(g2d);
        }
        
        // Draw ball with shadow
        g2d.setColor(new Color(0, 0, 0, 50));
        g2d.fillOval(ballX - ballSize/2 + 2, ballY - ballSize/2 + 2, ballSize, ballSize);
        
        g2d.setColor(Color.RED);
        g2d.fillOval(ballX - ballSize/2, ballY - ballSize/2, ballSize, ballSize);
        g2d.setColor(new Color(139, 0, 0));
        g2d.setStroke(new BasicStroke(2));
        g2d.drawOval(ballX - ballSize/2, ballY - ballSize/2, ballSize, ballSize);
        
        // Draw particles
        for(Particle particle : particles) {
            particle.draw(g2d);
        }
        
        // Draw scoreboard
        drawScoreboard(g2d);
        
        // Draw game time
        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Arial", Font.BOLD, 20));
        g2d.drawString("⏱ " + (gameTime / 60) + ":" + String.format("%02d", gameTime % 60), 20, 30);
        
        // Draw goal message
        if(System.currentTimeMillis() - lastGoalTime < 2000) {
            g2d.setColor(new Color(255, 215, 0));
            g2d.setFont(new Font("Arial", Font.BOLD, 50));
            FontMetrics fm = g2d.getFontMetrics();
            int msgWidth = fm.stringWidth(lastGoalMessage);
            g2d.drawString(lastGoalMessage, getWidth()/2 - msgWidth/2, getHeight()/2 - 50);
        }
        
        // Draw instructions
        g2d.setColor(new Color(255, 255, 255, 200));
        g2d.setFont(new Font("Arial", Font.PLAIN, 14));
        g2d.drawString("🎮 اسحب اللاعبين الخضر للتحكم بهم", 20, getHeight() - 10);
    }
    
    private void drawScoreboard(Graphics2D g2d) {
        int boardWidth = 220;
        int boardHeight = 110;
        int boardX = getWidth() - boardWidth - 20;
        int boardY = 20;
        
        // Background with gradient
        GradientPaint gradient = new GradientPaint(boardX, boardY, new Color(0, 0, 0, 200), 
                                                    boardX, boardY + boardHeight, new Color(50, 50, 50, 200));
        g2d.setPaint(gradient);
        g2d.fillRoundRect(boardX, boardY, boardWidth, boardHeight, 15, 15);
        g2d.setColor(new Color(255, 215, 0));
        g2d.setStroke(new BasicStroke(3));
        g2d.drawRoundRect(boardX, boardY, boardWidth, boardHeight, 15, 15);
        
        // AI team (Blue)
        g2d.setColor(new Color(0, 100, 200));
        g2d.fillRoundRect(boardX + 10, boardY + 10, 90, 40, 10, 10);
        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Arial", Font.BOLD, 14));
        g2d.drawString("🤖 الكمبيوتر", boardX + 20, boardY + 28);
        g2d.setFont(new Font("Arial", Font.BOLD, 24));
        g2d.drawString(String.valueOf(aiScore), boardX + 45, boardY + 48);
        
        // VS text
        g2d.setFont(new Font("Arial", Font.BOLD, 18));
        g2d.setColor(new Color(255, 215, 0));
        g2d.drawString("VS", boardX + 95, boardY + 65);
        
        // Player team (Green)
        g2d.setColor(new Color(0, 180, 0));
        g2d.fillRoundRect(boardX + 120, boardY + 60, 90, 40, 10, 10);
        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Arial", Font.BOLD, 14));
        g2d.drawString("👤 أنت", boardX + 145, boardY + 78);
        g2d.setFont(new Font("Arial", Font.BOLD, 24));
        g2d.drawString(String.valueOf(playerScore), boardX + 155, boardY + 98);
    }
    
    public void run() {
        long lastTime = System.currentTimeMillis();
        
        while(true) {
            try {
                // Update game time
                long currentTime = System.currentTimeMillis();
                if(currentTime - lastTime >= 1000) {
                    gameTime++;
                    lastTime = currentTime;
                }
                
                // Update ball position
                ballX += ballSpeedX;
                ballY += ballSpeedY;
                
                // Apply friction
                ballSpeedX *= friction;
                ballSpeedY *= friction;
                
                if(Math.abs(ballSpeedX) < 0.1) ballSpeedX = 0;
                if(Math.abs(ballSpeedY) < 0.1) ballSpeedY = 0;
                
                // Wall collision
                if(ballX - ballSize/2 <= 0 || ballX + ballSize/2 >= getWidth()) {
                    ballSpeedX = -ballSpeedX * 0.8;
                    ballX = Math.max(ballSize/2, Math.min(getWidth() - ballSize/2, ballX));
                    playBounceSound();
                }
                
                boolean inTopGoal = ballX >= getWidth()/2 - goalWidth/2 && 
                                   ballX <= getWidth()/2 + goalWidth/2 && 
                                   ballY - ballSize/2 <= goalHeight;
                                   
                boolean inBottomGoal = ballX >= getWidth()/2 - goalWidth/2 && 
                                      ballX <= getWidth()/2 + goalWidth/2 && 
                                      ballY + ballSize/2 >= getHeight() - goalHeight;
                
                // Goals
                if(inTopGoal && ballY - ballSize/2 <= 0) {
                    playerScore++;
                    lastGoalMessage = "⚽ هدف! 🎉";
                    lastGoalTime = System.currentTimeMillis();
                    createCelebration();
                    playGoalSound();
                    resetBall();
                }
                
                if(inBottomGoal && ballY + ballSize/2 >= getHeight()) {
                    aiScore++;
                    lastGoalMessage = "😞 هدف للكمبيوتر";
                    lastGoalTime = System.currentTimeMillis();
                    playGoalSound();
                    resetBall();
                }
                
                if(!inTopGoal && ballY - ballSize/2 <= 0) {
                    ballSpeedY = -ballSpeedY * 0.8;
                    ballY = ballSize/2;
                    playBounceSound();
                }
                if(!inBottomGoal && ballY + ballSize/2 >= getHeight()) {
                    ballSpeedY = -ballSpeedY * 0.8;
                    ballY = getHeight() - ballSize/2;
                    playBounceSound();
                }
                
                // Update AI players
                updateAIPlayers();
                
                // Check collisions
                checkPlayerCollision(aiTeam);
                checkPlayerCollision(playerTeam);
                
                // Update particles
                for(int i = particles.size() - 1; i >= 0; i--) {
                    Particle p = particles.get(i);
                    p.update();
                    if(p.isDead()) {
                        particles.remove(i);
                    }
                }
                
                repaint();
                Thread.sleep(20);
                
            } catch(InterruptedException ie) {
                ie.printStackTrace();
            }
        }
    }
    
    private void updateAIPlayers() {
        for(Player ai : aiTeam) {
            double distToBall = Math.sqrt(Math.pow(ballX - ai.getCenterX(), 2) + 
                                         Math.pow(ballY - ai.getCenterY(), 2));
            
            // إذا الكرة قريبة من اللاعب (أقل من 150 بكسل)
            if(distToBall < 150) {
                // اتجه نحو الكرة
                double angle = Math.atan2(ballY - ai.getCenterY(), ballX - ai.getCenterX());
                int speed = 2;
                
                ai.x += (int)(Math.cos(angle) * speed);
                ai.y += (int)(Math.sin(angle) * speed);
            } else {
                // ارجع للمركز الأصلي ببطء
                if(Math.abs(ai.x - ai.homeX) > 5) {
                    ai.x += (ai.homeX - ai.x) * 0.02;
                }
                if(Math.abs(ai.y - ai.homeY) > 5) {
                    ai.y += (ai.homeY - ai.y) * 0.02;
                }
            }
            
            // Keep within bounds
            ai.x = Math.max(0, Math.min(getWidth() - ai.width - 10, ai.x));
            ai.y = Math.max(0, Math.min(getHeight() - ai.height - 25, ai.y));
        }
    }
    
    private void checkPlayerCollision(ArrayList<Player> team) {
        for(Player p : team) {
            int centerX = p.getCenterX();
            int centerY = p.getCenterY();
            
            int closestX = Math.max(p.x - 8, Math.min(ballX, p.x + p.width + 8));
            int closestY = Math.max(p.y, Math.min(ballY, p.y + p.height + 20));
            
            int distX = ballX - closestX;
            int distY = ballY - closestY;
            double distance = Math.sqrt(distX * distX + distY * distY);
            
            if(distance < ballSize/2 + 5) {
                double angle = Math.atan2(ballY - centerY, ballX - centerX);
                double speed = 10;
                ballSpeedX = Math.cos(angle) * speed;
                ballSpeedY = Math.sin(angle) * speed;
                
                ballX = (int)(centerX + Math.cos(angle) * (ballSize/2 + 30));
                ballY = (int)(centerY + Math.sin(angle) * (ballSize/2 + 30));
                
                playKickSound();
            }
        }
    }
    
    private void resetBall() {
        ballX = getWidth() / 2;
        ballY = getHeight() / 2;
        ballSpeedX = 0;
        ballSpeedY = 0;
        
        try {
            Thread.sleep(2000);
        } catch(InterruptedException e) {
            e.printStackTrace();
        }
    }
    
    private void createCelebration() {
        for(int i = 0; i < 50; i++) {
            particles.add(new Particle(ballX, ballY));
        }
    }
    
    // Simple sound generation using Java Beep (محدود لكن يشتغل بدون ملفات)
    private void playGoalSound() {
        new Thread(() -> {
            try {
                Toolkit.getDefaultToolkit().beep();
                Thread.sleep(100);
                Toolkit.getDefaultToolkit().beep();
                Thread.sleep(100);
                Toolkit.getDefaultToolkit().beep();
            } catch(Exception e) {}
        }).start();
    }
    
    private void playKickSound() {
        new Thread(() -> {
            Toolkit.getDefaultToolkit().beep();
        }).start();
    }
    
    private void playBounceSound() {
        // Subtle beep for bounce
    }
    
    @Override
    public void mousePressed(MouseEvent e) {
        int x = e.getX();
        int y = e.getY();
        
        // Only allow dragging player team (green)
        for(Player p : playerTeam) {
            if(p.contains(x, y)) {
                draggedPlayer = p;
                dragOffsetX = x - p.x;
                dragOffsetY = y - p.y;
                p.isDragging = true;
                return;
            }
        }
    }
    
    @Override
    public void mouseDragged(MouseEvent e) {
        if(draggedPlayer != null) {
            draggedPlayer.x = e.getX() - dragOffsetX;
            draggedPlayer.y = e.getY() - dragOffsetY;
            
            draggedPlayer.x = Math.max(0, Math.min(getWidth() - draggedPlayer.width - 10, draggedPlayer.x));
            draggedPlayer.y = Math.max(0, Math.min(getHeight() - draggedPlayer.height - 25, draggedPlayer.y));
        }
    }
    
    @Override
    public void mouseReleased(MouseEvent e) {
        if(draggedPlayer != null) {
            draggedPlayer.isDragging = false;
            draggedPlayer = null;
        }
    }
    
    @Override
    public void mouseClicked(MouseEvent e) {}
    
    @Override
    public void mouseEntered(MouseEvent e) {}
    
    @Override
    public void mouseExited(MouseEvent e) {}
    
    @Override
    public void mouseMoved(MouseEvent e) {}
}

// Particle class for celebration effects
class Particle {
    double x, y;
    double vx, vy;
    Color color;
    int life = 50;
    
    public Particle(int x, int y) {
        this.x = x;
        this.y = y;
        double angle = Math.random() * Math.PI * 2;
        double speed = Math.random() * 5 + 2;
        this.vx = Math.cos(angle) * speed;
        this.vy = Math.sin(angle) * speed;
        
        int colorChoice = (int)(Math.random() * 5);
        switch(colorChoice) {
            case 0: color = Color.YELLOW; break;
            case 1: color = Color.ORANGE; break;
            case 2: color = Color.RED; break;
            case 3: color = Color.MAGENTA; break;
            default: color = Color.CYAN;
        }
    }
    
    public void update() {
        x += vx;
        y += vy;
        vy += 0.2; // gravity
        life--;
    }
    
    public boolean isDead() {
        return life <= 0;
    }
    
    public void draw(Graphics2D g2d) {
        g2d.setColor(new Color(color.getRed(), color.getGreen(), color.getBlue(), 
                              Math.min(255, life * 5)));
        g2d.fillOval((int)x, (int)y, 6, 6);
    }
}

class Game {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("⚽ لعبة كرة القدم - Soccer Game 🎮");
            SoccerPanel panel = new SoccerPanel();
            frame.setContentPane(panel);
            
            frame.setSize(800, 650);
            frame.setLocation(100, 50);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setVisible(true);
        });
    }
}