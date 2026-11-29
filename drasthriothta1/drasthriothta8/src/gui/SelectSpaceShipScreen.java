package gui;
import javax.swing.JPanel;

import javax.swing.JLabel;
import javax.swing.ImageIcon;
import javax.swing.JButton;


import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import Spaceships.*;



public class SelectSpaceShipScreen extends JPanel{

	private static final long serialVersionUID = 1L;
	
	public SelectSpaceShipScreen() {
		this.setLayout(new BorderLayout());
		this.setBackground(Color.BLACK);
		
		this.add(createNorthPanel(), BorderLayout.NORTH);
		this.add(createCenterPanel(), BorderLayout.CENTER);

	}
	
	private JPanel createNorthPanel() {
		JPanel panel = new JPanel();
		JLabel label = new JLabel("Please choose your Spaceship");
		panel.setBackground(Color.BLACK);
		panel.setPreferredSize(new Dimension(100, 100));
		label.setFont(new Font("Arcade Classic", Font.PLAIN, 30));
		label.setOpaque(true);
		label.setBackground(Color.BLACK);
		label.setForeground(Color.WHITE);
		panel.add(label);
		return panel;
	}
	
	private JPanel createCenterPanel() {
		JButton btnSpaceShipZero = new JButton();
		JButton btnSpaceShipAlpha = new JButton();
		JButton btnSpaceShipBeta = new JButton();
		JButton btnSpaceShipGama = new JButton();
		JButton btnSpaceShipDelta = new JButton();
		
		btnSpaceShipZero.setActionCommand("SZERO");
		btnSpaceShipAlpha.setActionCommand("SALPHA");
		btnSpaceShipBeta.setActionCommand("SBETA");
		btnSpaceShipGama.setActionCommand("SGAMA");
		btnSpaceShipDelta.setActionCommand("SDELTA");
		
		btnSpaceShipZero.setIcon(new ImageIcon(SpaceshipZero.img));
	    btnSpaceShipAlpha.setIcon(new ImageIcon(SpaceshipAlpha.img));
	    btnSpaceShipBeta.setIcon(new ImageIcon(SpaceshipBeta.img));
	    btnSpaceShipGama.setIcon(new ImageIcon(SpaceshipGama.img));
	    btnSpaceShipDelta.setIcon(new ImageIcon(SpaceshipDelta.img));
	    
	    makeBtnsTransparent(btnSpaceShipZero);
	    makeBtnsTransparent(btnSpaceShipAlpha);
	    makeBtnsTransparent(btnSpaceShipBeta);
	    makeBtnsTransparent(btnSpaceShipGama);
	    makeBtnsTransparent(btnSpaceShipDelta);
	    
	    ActionListener Listener = new ActionListener() {
	    	@Override
	    	public void actionPerformed(ActionEvent e) {
	    		String shipType = e.getActionCommand();
	    		System.out.println("Selected: " + shipType);
	    	
	    	
		    	Spaceship chosenShip = null;
		    	if(shipType.equals("SZERO")) chosenShip = new SpaceshipZero(400, 400);
		    	if(shipType.equals("SALPHA")) chosenShip = new SpaceshipAlpha(400, 400);
		    	if(shipType.equals("SBETA")) chosenShip = new SpaceshipBeta(400, 400);
		    	if(shipType.equals("SGAMA")) chosenShip = new SpaceshipGama(400, 400);
		    	if(shipType.equals("SDELTA")) chosenShip = new SpaceshipDelta(400, 400);
		    	
		        if (chosenShip != null) {
		            GamePlayScreen gameScreen = new GamePlayScreen(chosenShip);

					SpaceFrame.spaceFramePanel.add(gameScreen, "GAME");

					SpaceFrame.cardLayout.show(SpaceFrame.spaceFramePanel, "GAME");

	                gameScreen.requestFocusInWindow();
		        }
	    	}
	    };
	    
	    
	    btnSpaceShipZero.addActionListener(Listener);
	    btnSpaceShipAlpha.addActionListener(Listener);
	    btnSpaceShipBeta.addActionListener(Listener);
	    btnSpaceShipGama.addActionListener(Listener);
	    btnSpaceShipDelta.addActionListener(Listener);
	    
	    JPanel panel = new JPanel();
	    panel.setLayout(new GridLayout());
	    panel.setBackground(Color.BLACK);
	    panel.add(btnSpaceShipZero);
	    panel.add(btnSpaceShipAlpha);
	    panel.add(btnSpaceShipBeta);
	    panel.add(btnSpaceShipGama);
	    panel.add(btnSpaceShipDelta);


		return panel;
	}
	
	private void makeBtnsTransparent(JButton btn) {
		btn.setBackground(Color.BLACK);
		btn.setBorderPainted(false);
		btn.setFocusPainted(false);
		btn.setContentAreaFilled(false);
	}
	
	
	
	
	
	
	
}
