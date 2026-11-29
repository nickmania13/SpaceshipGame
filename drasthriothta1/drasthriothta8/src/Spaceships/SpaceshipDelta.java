package Spaceships;


import java.awt.*;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;

import Spaceships_Laserguns.Lasergun;
import mainPacket.MainClass;


public class SpaceshipDelta extends Spaceship {

	public static Image img;
	static {
		try {
			SpaceshipDelta.img = ImageIO.read(MainClass.class.getResource("../images/DELTA.png"));
		}
		catch (Exception ex) {
			System.out.println(ex);
		}
	}
	
	
	public SpaceshipDelta(int x, int y) {
		super(x, y, "SpaceshipDelta", img, new Lasergun( Color.CYAN));
		super.SpaceShipImageIcon = new ImageIcon(SpaceshipDelta.img);
		
	}
	
	@Override
	protected int movementspeed() {
		return 40;
	}
	
}








