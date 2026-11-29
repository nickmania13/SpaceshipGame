package Spaceships;

import java.util.Random;
import java.awt.*;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;

import Spaceships_Laserguns.Lasergun;
import mainPacket.MainClass;

public class SpaceshipEnemy extends Spaceship {

	public static Image img;
	public static Random rand = new Random();

	int zari1 = rand.nextInt(5, 15);
	public int zari2;

	static {
		try {
			SpaceshipEnemy.img = ImageIO.read(MainClass.class.getResource("../images/ENEMY.png"));
		}
		catch (Exception ex) {
			System.out.println(ex);
		}
	}
	
	public SpaceshipEnemy(int x, int y) {
		super(x, y, "SpaceshipEnemy", img, new Lasergun( Color.RED));
		Image scaledImg = SpaceshipEnemy.img.getScaledInstance(100, 100, Image.SCALE_SMOOTH);
		super.SpaceShipImageIcon = new ImageIcon(scaledImg);
	}
	
	@Override
	public int movementspeed() {
		return zari1;
	}

	public void resetFireTimer(){
		this.zari2 = rand.nextInt(7, 26);
	}

	public void setX(int newX){
		this.xcord = newX;
	}
	
}








