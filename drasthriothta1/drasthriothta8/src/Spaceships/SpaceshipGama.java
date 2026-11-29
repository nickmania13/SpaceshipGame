package Spaceships;

import java.awt.*;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;

import Spaceships_Laserguns.Lasergun;
import mainPacket.MainClass;

public class SpaceshipGama extends Spaceship {

	public static Image img;
	static {
		try {
			SpaceshipGama.img = ImageIO.read(MainClass.class.getResource("../images/GAMA.png"));
		}
		catch (Exception ex) {
			System.out.println(ex);
		}
	}
	
	public SpaceshipGama(int x, int y) {
		super(x, y, "SpaceshipGama", img, new Lasergun( Color.GREEN));
		super.SpaceShipImageIcon = new ImageIcon(SpaceshipGama.img);
	}
	
	@Override
	protected int movementspeed() {
		return 30;
	}
	
}








