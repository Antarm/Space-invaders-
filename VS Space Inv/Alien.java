import java.util.*;
import java.awt.*;


public class Alien {
  public int x, y,cooldown;
  private static int rightleft=5;
  private Rectangle hitbox;
  public static int points;
  
  int m=0;
  Alien(int xx, int yy){
   x = xx;
   y = yy;
   hitbox = new Rectangle(x,y,40,40);
   
  }
  
  public void setDir(int r){
    rightleft = r;
  }
  public static void fall(ArrayList<Alien> aliens){ //moves aliens down as a group
    for(Alien i : aliens){
     
      
      i.y += 1;
   
  
    }
  }
  public static int checkDead(int screen){
    if (SpaceInvadersPanel.aliens.size()<=0){ //if no more aliens
      return SpaceInvadersPanel.level2; //return to gameover
    }
    else{
      return screen;
    }
  }
  
  public void move(){

    
    cooldown--;
    if(cooldown<=0 ){ //delays makes it move one at a time instead of frame by frame
      x += rightleft;
      cooldown=10;
    
    
     hitbox = new Rectangle(x,y,50,50);//new alien hitbox
    
    
    }
    
  }
  public static void getHit(ArrayList<Alien> aliens, ArrayList<Bullet> bullets){ //checks if alien gets hit
    for(int j = 0; j < aliens.size(); j++){ 
      Alien alien = aliens.get(j); 
      for(int i = 0; i < bullets.size() ; i++){ 
        Bullet bullet = bullets.get(i);
       
        if (alien.hitbox.intersects(bullet.getX(),bullet.getY(),3,8)){ 
          //if they get hit it removes the bullet and the alien 
          bullets.remove(i); 
          aliens.remove(j); 
          points+=100;//adds 100 points every kill

          break;

      }
    }
  }
  }
  public void shoot(ArrayList<Alien> aliens, ArrayList<AlienBullet> alienbullet){ //aliens shooting
    int random = Util.randint(0, 200);//limits the aliens shooting time
      if(random <2){ 
        Rectangle under = new Rectangle(x+24, y+60 , 50, 800-y-64); //checks if alien under them,if so it shoots 
        for(Alien alien : aliens){
          if (alien.hitbox.intersects(under)){ 
            return; 
          }
        }
        alienbullet.add(new AlienBullet(x+24,y+60)); 
      
    }
  }
  
  public void checkWall(){
    
    if (x <= 20){
      
      rightleft = 5;
//if aliens between the borders move right
      fall(SpaceInvadersPanel.aliens);
      
 
      

     
    }
    
      
      
    
    if (x +70>= 800){
      
      rightleft = -5;//if aliens between the borders move left
      fall(SpaceInvadersPanel.aliens);
    }
    if(y>600){//if aliens reach the bottom the game will end
      SpaceInvadersPanel.screen=SpaceInvadersPanel.ending;
    }

    
  }
  
} 
  

