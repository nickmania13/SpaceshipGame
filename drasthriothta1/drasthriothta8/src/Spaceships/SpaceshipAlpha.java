package Spaceships;

import java.awt.*;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;

import Spaceships_Laserguns.Lasergun;
import mainPacket.MainClass;

public class SpaceshipAlpha extends Spaceship {

	public static Image img;
	static {
		try {
			SpaceshipAlpha.img = ImageIO.read(MainClass.class.getResource("../images/ALPHA.png"));
		}
		catch (Exception ex) {
			System.out.println(ex);
		}
	}

	public SpaceshipAlpha(int x, int y) {
		super(x, y, "SpaceshipAlpha", img, new Lasergun( Color.BLUE));
		super.SpaceShipImageIcon = new ImageIcon(SpaceshipAlpha.img);
	}
	
	@Override
	protected int movementspeed() {
		return 10;
	}
	
}








