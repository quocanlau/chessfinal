package view;

import java.awt.GridLayout;
import javax.swing.*;

import controller.GameController;

public class CenterPanel extends JPanel{
	
	public CellPanel[][] boardCells = new CellPanel[8][8];
	private GameController gameController;
	
	
	public CenterPanel() {
		
		this.setLayout(new GridLayout(8, 8));
		boolean isWhile = true;
		for(int i=0; i<8; i++) {
			for(int j=0; j<8; j++) {
				CellPanel cellPanel = new CellPanel(isWhile, i ,j);
				this.add(cellPanel);
				boardCells[i][j] = cellPanel;
				isWhile = !isWhile;
			}
			isWhile = !isWhile;
		}
	}
	
	public void setGameController(GameController controller) {
		this.gameController = controller;
	}
	
	public void OnClickCellPanel(int x, int y) {
		if (gameController != null) {
			gameController.onCellClicked(x, y);
		}
	}
	
	public void DeselectAllCells(){
		for(int i=0; i<8; i++) {
			for(int j=0; j<8; j++) {
				boardCells[i][j].Deselect();
			}
		}
	}
}
