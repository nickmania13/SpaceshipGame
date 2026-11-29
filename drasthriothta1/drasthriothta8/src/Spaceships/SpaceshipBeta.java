package Spaceships;

import java.awt.*;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;

import Spaceships_Laserguns.Lasergun;
import mainPacket.MainClass;

public class SpaceshipBeta extends Spaceship {

	
	public static Image img;
	static {
		try {
			SpaceshipBeta.img = ImageIO.read(MainClass.class.getResource("../images/BETA.png"));
		}
		catch (Exception ex) {
			System.out.println(ex);
		}
	}
	
	public SpaceshipBeta(int x, int y) {
		super(x, y, "SpaceshipBeta", img, new Lasergun( Color.WHITE));
		super.SpaceShipImageIcon = new ImageIcon(SpaceshipBeta.img);
	}
	
	@Override
	protected int movementspeed() {
		return 20;
	}
	
	
}








