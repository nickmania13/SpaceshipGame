package Spaceships;

import Spaceships_Laserguns.Lasergun;

import java.awt.Image;

import javax.swing.ImageIcon;

public abstract class Spaceship implements Navigation {

	protected ImageIcon SpaceShipImageIcon;
	public ImageIcon getIcon() {
		return SpaceShipImageIcon;
	}
	protected int xcord;
	protected int ycord;
	protected String name;
	public Lasergun gun;
	
	
	public Spaceship(int x, int y, String name, Image img, Lasergun gun){
		this.SpaceShipImageIcon = new ImageIcon(img);
		this.xcord = x;
		this.ycord = y;
		this.name = name;
		this.gun = gun;
	}
	
	protected abstract int movementspeed();
	
	@Override
	public int MoveUp() {
		ycord -= movementspeed();
		return ycord;
	}

	@Override
	public int MoveDown() {
		ycord += movementspeed();
		return ycord;
	}

	@Override
	public int MoveLeft() {
		xcord -= movementspeed();
		return xcord;
	}

	@Override
	public int MoveRight() {
		xcord += movementspeed();
		return xcord;
	}
	
	public void printCoords() {
		System.out.println(name + " Xcoords:" + xcord + " Ycoords:" + ycord);
	}
	
	public int getX() {
		return xcord;
	}
	
	public int getY() {
		return ycord;
	}
}


