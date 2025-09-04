//Malik Antar
//Simple game assignment 
//Space Invaders
//ICS4U-02
//This is a BETTER VERSION space invaders, it has amazing graphics with beutiful pictures, the goal in this game is to kill all the aliens before they reach you and you have 3 lives, once you beat the first stage you move on top the next stage which is alot more harder than the first one.


import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.util.ArrayList;


class SpaceInvadersPanel extends JPanel implements KeyListener, ActionListener, MouseListener{
  

 //array lists for enties
 public ArrayList<Bullet> bullets; 
 public static ArrayList<AlienBullet> alienbullet;
 public static ArrayList<Alien> aliens;
 public static ArrayList<Shield> shields;


 public Rectangle level1;
 public static int screen = 0;
 private boolean []keys;
 Timer timer;
 public int gunHeat;
 Paddle p1;
 int score1=0, score2=0;
 public static final int ending = 3;
 public static final int level2 = 4;
 //pictures

 static Image spaceship;
 Image alien;
 Image gameover;
 Image victory;
 
 public SpaceInvadersPanel(){//const
  keys = new boolean[KeyEvent.KEY_LAST+1];
  setPreferredSize(new Dimension(800, 800));
  
//array lists for enties
  bullets = new ArrayList<Bullet>();
  aliens =new ArrayList<Alien>();
  alienbullet =new ArrayList<AlienBullet>();
  shields =new ArrayList<Shield>();
  
  
  level1 = new Rectangle(300,350,170,50);
  
  p1 = new Paddle(190, KeyEvent.VK_A, KeyEvent.VK_D);//makes the player
  setFocusable(true);
  requestFocus();
  addKeyListener(this);
  addMouseListener(this);
  timer = new Timer(19, this);

 //pictures
 alien = new ImageIcon("alien.png").getImage();
 spaceship = new ImageIcon("spaceship.png").getImage();
 gameover =new ImageIcon("gameover.png").getImage();
 victory =new ImageIcon("victory.png").getImage();
//adding aliens
  for(int j = 0; j < 3; j++){ 
    for(int i = 0; i < 10; i++){ 
      aliens.add(new Alien( 90 + 70*i, 100 + 60*j)); }}

      //adding shields
      for( int i = 0; i < 4; i ++){
        for(int j = 0; j < 8; j ++){
          for(int k = 0; k <= 20; k++){
            shields.add(new Shield(60 + 4*k + 180 * i, 630 + 4 * j));
          }
        }
      }
    
  
  }



 


 public void move(){
   p1.move(keys);
   //making the player bullets, alien bullets, and aliens move
   for (int i=0; i<bullets.size(); i++){
    bullets.get(i).move();
   
   }
   for (int i=0; i<alienbullet.size(); i++){
    alienbullet.get(i).move();
   
   }
   for (int i=0; i<aliens.size(); i++){
    aliens.get(i).move();
    
   }
   for (int i=0; i<aliens.size(); i++){
    aliens.get(i).checkWall();
     
    
   }
   gunHeat--;//cooldown for the gun to shoot
   if(gunHeat<= 0 && keys[KeyEvent.VK_SPACE]){
     gunHeat = 20;
    bullets.add(new Bullet(Paddle.x+23,700));
        
  }
   }
      
  
   
 @Override
 public void actionPerformed(ActionEvent e){
  if(screen>0){
    move();  // never draw in move
    repaint();  // only draw

  }
    
  
  }
   

 
 @Override
 public void keyReleased(KeyEvent ke){
  int key = ke.getKeyCode();
  keys[key] = false;
 } 
 
 @Override
 public void keyPressed(KeyEvent ke){
  int key = ke.getKeyCode();
  keys[key] = true;
 }
 
 @Override
 public void keyTyped(KeyEvent ke){}
 @Override
 public void mouseClicked(MouseEvent e){
  timer.start();
 
 
  
  
 }
 



 @Override
 public void mouseEntered(MouseEvent e){}

 @Override
 public void mouseExited(MouseEvent e){}

 @Override
 public void mousePressed(MouseEvent e){
  if(level1.contains(new Point(e.getX(), e.getY()))){//sees if you click on the start button
    screen =1;
  }
  if(screen == 3){
    //resetting everything
    keys = new boolean[KeyEvent.KEY_LAST+1];
    setPreferredSize(new Dimension(800, 800));
    
  
    bullets = new ArrayList<Bullet>();
    aliens =new ArrayList<Alien>();
    alienbullet =new ArrayList<AlienBullet>();
    
    
    level1 = new Rectangle(300,350,170,50);
    
    p1 = new Paddle(190, KeyEvent.VK_A, KeyEvent.VK_D);
    setFocusable(true);
    requestFocus();
    addKeyListener(this);
    addMouseListener(this);
    timer = new Timer(19, null);

    
    
    for(int j = 0; j < 3; j++){
    for(int i = 0; i < 10; i++){
      aliens.add(new Alien( 90 + 70*i, 100 + 60*j));
    }
    
  }
  for( int i = 0; i < 4; i ++){
    for(int j = 0; j < 8; j ++){
      for(int k = 0; k <= 20; k++){
        shields.add(new Shield(60 + 4*k + 180 * i, 630 + 4 * j));
      }
    }
  }
    
     
    screen = 1;
   }
   if(screen == 4){
    //resetting all variables when next level
    keys = new boolean[KeyEvent.KEY_LAST+1];
    setPreferredSize(new Dimension(800, 800));
    
  
    bullets = new ArrayList<Bullet>();
    aliens =new ArrayList<Alien>();
    alienbullet =new ArrayList<AlienBullet>();
    
    
    level1 = new Rectangle(300,350,170,50);
    
    p1 = new Paddle(190, KeyEvent.VK_A, KeyEvent.VK_D);
    setFocusable(true);
    requestFocus();
    addKeyListener(this);
    addMouseListener(this);
    timer = new Timer(19, null);

    
    //adds another row of aliens to make the level harder
    for(int j = 0; j < 4; j++){
    for(int i = 0; i < 10; i++){
      aliens.add(new Alien( 90 + 70*i, 100 + 60*j));
    }
  }
    
     
    screen = 1;
   }
    
 }

 @Override
 public void mouseReleased(MouseEvent e){}
 
 @Override
 public void paint(Graphics g){ 

  if(screen==1){
     
   g.setColor(Color.BLACK);
   g.fillRect(0,0,800,800);
//draws alien bullet
   for (int i = 0; i < alienbullet.size(); i++){
    g.setColor(Color.GREEN);
    g.fillOval(alienbullet.get(i).x,alienbullet.get(i).y,5,5);
      }
//-----------------------------------------------------------
//draws player bullets
   for (int i = 0; i < bullets.size(); i++){
    g.setColor(Color.WHITE);
    g.fillOval(bullets.get(i).x,bullets.get(i).y,5,5);
      }
//-----------------------------------------------------------  
// draws aliens  
   for (int i = 0; i < aliens.size(); i++){
    g.setColor(Color.ORANGE);
    g.drawImage(alien,aliens.get(i).x,aliens.get(i).y,null);
   }
   //-----------------------------------------------------------
   //draws shield
   Shield.draw(g,shields);
   //-----------------------------------------------------------
   //draws borders
   for(int i =0; i<1080; i+=790){
   g.setColor(Color.blue);
   g.fillRect(0,0,800,10);
   g.fillRect(i,0,10,810);
   }
   //-----------------------------------------------------------
   //making the aliens shoot
   for(int i = 0; i < aliens.size(); i++){ 
    Alien a = aliens.get(i);
    a.shoot(aliens, alienbullet); 
    
   }



   screen = Paddle.checkDead(screen);//checks if player is dead whiich would return to gamending screen
   screen = Alien.checkDead(screen);//checks if aliens are dead whiich would return to victory screen
   p1.hit(alienbullet);
   
   Alien.getHit(aliens, bullets);//checks if aliens got hit
   Shield.getHitalien(shields,alienbullet);//checks if shields get hit by aliens
   Shield.getHit(shields, bullets);//checks if shields get hit by player
   Font font = new Font ("Bahnschrift", Font.BOLD , 50);
   g.setFont(font);
   g.drawString(Alien.points + " Points " ,10, 60); 
   g.drawString(Paddle.lives + " Lives left" ,500, 60); //lives left on top right of screen
   g.drawImage(spaceship,Paddle.x,Paddle.y,null);
   
   
  }
  else if(screen==0) {
    Paddle.lives=3;
    
    //draws the intro 
    g.setColor(Color.BLACK);
    g.fillRect(0,0,800,800);
    g.setColor(Color.GREEN);
    g.fillRect(300,350,170,50);
    g.setColor(Color.BLACK);
    g.fillRect(301,351,168,48);
    Font font = new Font ("Bahnschrift", Font.BOLD , 80);
    g.setFont(font);
    g.setColor(Color.GREEN);
    g.drawString("SPACE INVADERS", 45,150);
    Font font2 = new Font ("Bahnschrift", Font.BOLD , 50);
    g.setFont(font2);
    g.setColor(Color.GREEN);
    g.drawString("START", 301,393);

  }
  if(screen==ending){
    //draws the ending
  g.setColor(Color.BLACK); 
  g.fillRect(0,0,800, 800);
  g.drawImage(gameover, 185,50,null); 
  Font font = new Font ("Bahnschrift", Font.BOLD, 20);
  g.setFont(font);
  g.setColor(Color.LIGHT_GRAY);
  g.drawString("Click to restart", 300, 400);
  }
  if(screen==level2){
    g.setColor(Color.BLACK); 
    g.fillRect(0,0,800, 800);
    g.drawImage(victory, 80,50,null); 
    Font font = new Font ("Bahnschrift", Font.BOLD, 20);
    g.setFont(font);
    g.setColor(Color.WHITE);
    g.drawString("Click to go to level 2", 300, 400);
    }
}
  }

