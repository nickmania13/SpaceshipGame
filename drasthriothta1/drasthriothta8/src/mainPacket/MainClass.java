package mainPacket;

import gui.SpaceFrame;
import Sounds.GameAudio;

public class MainClass {

	public static int cosmosWidth = 800;
	public static int cosmosHeight = 600;
	public static int spaceshipWidth = 100;
	public static int x = 0;
	public static int y = 450;
	public static SpaceFrame mySpaceShipGame;
	public static GameAudio audio;
	
	public static void main (String[] args) {

		audio = new GameAudio();

		
		mySpaceShipGame = new SpaceFrame(cosmosWidth, cosmosHeight);
			
		
	}
}








