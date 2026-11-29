package gui;
import javax.swing.JPanel;
import javax.swing.Timer;


import Spaceships.Spaceship;
import Spaceships.SpaceshipEnemy;

import Spaceships_Laserguns.Laser;


import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.Iterator;
import java.util.LinkedList;


public class GamePlayScreen extends JPanel{

	private static final long serialVersionUID = 1L;
	public Spaceship spaceShip;
	public SpaceshipEnemy enemy = new SpaceshipEnemy(400, 75);
	public int enemyMovementSpeed = enemy.movementspeed();
	private LinkedList<Laser> bulletsplayer = new LinkedList<>();
	private LinkedList<Laser> bulletsenemy = new LinkedList<>();
	private int randtimer = 80;

	private int playerHealth = 2;
	private int enemyHealth = 20;
	private Timer gameLoop;



	GamePlayScreen(Spaceship selectedShip){
		this.setBackground(Color.BLACK);
		this.setVisible(true);
		
		this.spaceShip = selectedShip;
		
		this.setFocusable(true);
        this.requestFocusInWindow();
		
		
		this.addKeyListener(new KeyAdapter(){
			@Override
			public void keyPressed(KeyEvent e) {
				if(e.getKeyCode() == KeyEvent.VK_UP) spaceShip.MoveUp();
				if(e.getKeyCode() == KeyEvent.VK_DOWN) spaceShip.MoveDown();
				if(e.getKeyCode() == KeyEvent.VK_LEFT) spaceShip.MoveLeft();
				if(e.getKeyCode() == KeyEvent.VK_RIGHT) spaceShip.MoveRight();
				if(e.getKeyCode() == KeyEvent.VK_SPACE) {
					Laser newBullet = spaceShip.gun.fire(spaceShip.getX(), spaceShip.getY());
					bulletsplayer.add(newBullet);
					repaint();
				}
				if(e.getKeyCode() == KeyEvent.VK_B) SpaceFrame.cardLayout.show(SpaceFrame.spaceFramePanel, "SELECT");
				repaint();

			}
			
		});

		gameLoop = new Timer(30, e -> {
			Iterator<Laser> iterator1 = bulletsplayer.iterator();
			while(iterator1.hasNext()){
				Laser b = iterator1.next();
				b.moveUp();

				if(b.getY()<0){
					iterator1.remove();
				}
			}

			Iterator<Laser> iterator2 = bulletsenemy.iterator();
			while(iterator2.hasNext()){
				Laser c = iterator2.next();
				c.moveDown();

				if(c.getY() > getHeight()){
					iterator2.remove();
				}
			}

			enemy.zari2--;
			if(enemy.zari2 <= 0){
				Laser enemyBullet = enemy.gun.fire(enemy.getX(), enemy.getY() + 100);
				bulletsenemy.add(enemyBullet);
				enemy.resetFireTimer();
			}

			randtimer--;
			if(randtimer <= 0){
				int newSpeed = 2 + SpaceshipEnemy.rand.nextInt(2, 8);
				if (enemyMovementSpeed > 0) {
					enemyMovementSpeed = newSpeed;
				} else {
					enemyMovementSpeed = -newSpeed;
				}
				randtimer = 80;
			}

			enemy.setX(enemy.getX() + enemyMovementSpeed);
			if(enemy.getX() > getWidth() - 80 || enemy.getX() < -20){
				enemyMovementSpeed *= -1;
			}

			Iterator<Laser> iteratorCollision1 = bulletsenemy.iterator();
			while(iteratorCollision1.hasNext()){
				Laser c = iteratorCollision1.next();

				if (c.getX() > spaceShip.getX() && c.getX() < spaceShip.getX() + 100 &&
						c.getY() > spaceShip.getY() && c.getY() < spaceShip.getY() + 100){

					playerHealth--;
					iteratorCollision1.remove();

					if(playerHealth <= 0){
						gameOver();
						return;
					}
				}

			}

			Iterator<Laser> iteratorCollision2 = bulletsplayer.iterator();
			while (iteratorCollision2.hasNext()) {
				Laser c = iteratorCollision2.next();

				if (c.getX() > enemy.getX() && c.getX() < enemy.getX() + 100 &&
						c.getY() > enemy.getY() && c.getY() < enemy.getY() + 100) {

					enemyHealth--;
					iteratorCollision2.remove();

					if (enemyHealth <= 0) {
						gameOver();
						return;
					}
				}
			}


			repaint();
		});
		gameLoop.start();
	}
	@Override
	public void paintComponent(Graphics g) {
		super.paintComponent(g);

		spaceShip.getIcon().paintIcon(this, g, spaceShip.getX(), spaceShip.getY());
		enemy.getIcon().paintIcon(this, g, enemy.getX(), enemy.getY());



		for(Laser b : bulletsplayer){
			g.setColor(spaceShip.gun.LaserColor);
			g.fillRect(b.getX(), b.getY(), 5, 15);
		}

		for(Laser c : bulletsenemy){
			g.setColor(enemy.gun.LaserColor);
			g.fillRect(c.getX(), c.getY(), 5, 15);
		}
	}

	private void gameOver() {
		gameLoop.stop();

		SpaceFrame.cardLayout.show(SpaceFrame.spaceFramePanel, "SELECT");


	}
	 
	
	
}
