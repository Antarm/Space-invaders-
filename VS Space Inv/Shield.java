import java.util.*;
import java.awt.*;


class Shield {
    public int x;
    public int y;
    public Rectangle shieldhb;
  
    public Shield(int xx, int yy){ //constructor
      x = xx;
      y = yy;
      shieldhb= new Rectangle (x,y,4,4);
    }
    public void draw(Graphics g){ //draws shield
        g.setColor(Color.LIGHT_GRAY);
        g.fillRect(x,y,4,4);
      }
    
      public static void draw(Graphics g, ArrayList<Shield> shields){ //draws all shields
        for(Shield s : shields){
          s.draw(g);
        }
      }
      public static void getHit(ArrayList<Shield> shields, ArrayList<Bullet> bullets){ //same as the aliens getting hit but instead of aliens its the shields 
        for(int j = 0; j < shields.size(); j++){ 
          Shield shield = shields.get(j); 
          for(int i = 0; i < bullets.size() ; i++){ 
            Bullet bullet = bullets.get(i);
           
            if (shield.shieldhb.intersects(bullet.getX(),bullet.getY(),3,8)){ 
              
              bullets.remove(i); 
              shields.remove(j); 
              break;
    
          }
        }
      }
      }
      public static void getHitalien(ArrayList<Shield> shields, ArrayList<AlienBullet> alienBullets){ //checks if it gets hit by aliens instead of the players
        for(int j = 0; j < shields.size(); j++){ 
          Shield shield = shields.get(j); 
          for(int i = 0; i < alienBullets.size() ; i++){ 
            AlienBullet alienb = alienBullets.get(i);
           
            if (shield.shieldhb.intersects(alienb.getX(),alienb.getY(),3,8)){ 
              
                alienBullets.remove(i); 
              shields.remove(j); 
              break;
    
          }
        }
      }
      }
    }
