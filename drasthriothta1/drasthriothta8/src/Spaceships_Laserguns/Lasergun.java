package Spaceships_Laserguns;
import java.awt.Color;


public class Lasergun {
    public Color LaserColor;
    public Lasergun(Color LaserColor){
        this.LaserColor = LaserColor;
    }

    public Laser fire(int x, int y){
        return new Laser(x, y);
    }
}
