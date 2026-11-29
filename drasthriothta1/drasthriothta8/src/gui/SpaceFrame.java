package gui;
import javax.swing.JFrame;
import javax.swing.JPanel;



import java.awt.CardLayout;


public class SpaceFrame extends JFrame{
	

	private static final long serialVersionUID = 1L;
	static int width, height;
	static SelectSpaceShipScreen selectSpaceShipScreen = new SelectSpaceShipScreen();
	static CardLayout cardLayout = new CardLayout();
	static JPanel spaceFramePanel = new JPanel();
	
	public SpaceFrame(int width, int height) {
		this.setSize(width, height);
		this.setTitle("Spaceship Game");
		this.setDefaultCloseOperation(EXIT_ON_CLOSE);
		this.setLocationRelativeTo(null);
		this.setFocusable(true);
		this.setResizable(true);
		
		setMasterPanel();
		
		this.setVisible(true);
	}
	
	void setMasterPanel() {
		spaceFramePanel.setLayout(cardLayout);
		spaceFramePanel.add(selectSpaceShipScreen, "SELECT");
		this.add(spaceFramePanel);
	}
	
}
