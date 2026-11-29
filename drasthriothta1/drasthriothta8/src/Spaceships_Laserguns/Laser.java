package Spaceships_Laserguns;
import mainPacket.MainClass ;

public class Laser {
    int x, y;
    int speed = 10;

    Laser(int x, int y){
        this.x = x + MainClass.spaceshipWidth/2;
        this.y = y;
    }

    public void moveUp(){
        this.y -= speed;
    }

    public void moveDown(){
        this.y += speed;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

}
