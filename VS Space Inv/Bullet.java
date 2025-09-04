
import java.awt.*;

public class Bullet {
 int x,y,d;
 public static Rectangle hitbox;

    
    public Bullet(int x1, int y1) {
     x=x1;
     y=y1;
    
     hitbox = new Rectangle(x,y,3,8);

    }
    public int getX(){ //returns x value
      return x;
    }
  
    public int getY(){ //returns y value
      return y;
    }
    public Rectangle bullhb(){//returns hitbox of the bullet
      return hitbox;
    }
     public void move(){//bullet goes up

      y-=10;
  
      

    }
    

}
class AlienBullet{
  int x,y,d;
  public static Rectangle hitbox;

     
     public AlienBullet(int x1, int y1) {
      x=x1;
      y=y1;

      hitbox = new Rectangle(x,y,3,8);
 
     }
     public Rectangle bullhb(){//returns hitbox
       return hitbox;
     }
      public void move(){ //bullet goes down

         y+=10;
       
       
 
     }
      public int getY() {//returns y value
        return y;
      }
    public int getX() {//returns x value
        return x;
    }
    }
