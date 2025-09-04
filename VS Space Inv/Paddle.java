/**
 * @(#)Paddle.java
 *
 *
 * @author 
 * @version 1.00 2022/10/26
 */
import java.awt.*;

import java.util.ArrayList;
public class Paddle {
 static int  y;
int left;
int right;
static int lives; 
 public static int x;

    public Paddle(int xx, int l, int r) {
     x=xx;
     y = 700;
     left = l;
     right = r;
     lives = 3;
   
    }
    //delay function 
  public static void delay (long len){
  try {
      Thread.sleep (len);
  }
  catch (InterruptedException ex) {
      System.out.println("delay");
  }
    }
    public int getX(){ //returns x value
        return x;
      }
    
      public int getY(){ //returns y value
        return y;
      }

      //moves the player 
    public void move(boolean []keys){
     if(keys[left] && x>10){

      x -= 10;
     }
     if(keys[right] && x<750){
      x += 10;
     }
    }
    public Rectangle hitB(){//hitbox of the player
     return new Rectangle(x,y,40,40);
    }
    public static int checkDead(int screen){ //checks if you are dead.
    if(lives == 0){
      Alien.points=0;
      return SpaceInvadersPanel.ending;
      
    }
    else{
      return screen;
    }
  }
    public void hit(ArrayList<AlienBullet> alienbullets){ //if the alien bullets hits the player
        AlienBullet alienbullet;
        for(int i=0; i<alienbullets.size(); i++){ 
          alienbullet = alienbullets.get(i);
          Rectangle bull_box = new Rectangle(alienbullet.getX(), alienbullet.getY(), 5, 5); //gets hitbox of bullet
          if(bull_box.intersects(hitB())){ //checks if bullet is hitting ship
            
            alienbullets.remove(i); //removes bullet
            delay(500);
            lives -= 1; //removes lives
          }
        }
      }
    public void draw(Graphics g){
    g.drawImage(SpaceInvadersPanel.spaceship,x,y,null);//draws the spaceship/player


    }
    
}