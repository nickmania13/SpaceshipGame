package Spaceships;

import java.awt.*;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;

import Spaceships_Laserguns.Lasergun;
import mainPacket.MainClass;

public class SpaceshipZero extends Spaceship {

	public static Image img;
	static {
		try {
			SpaceshipZero.img = ImageIO.read(MainClass.class.getResource("../images/ZERO.png"));
		}
		catch (Exception ex) {
			System.out.println(ex);
		}
	}
	
	public SpaceshipZero(int x, int y) {
		super(x, y, "SpaceshipZero", img, new Lasergun( Color.white));
		super.SpaceShipImageIcon = new ImageIcon(SpaceshipZero.img);
	}
	
	@Override
	protected int movementspeed() {
		return 5;
	}


	
}








