package main;

import java.awt.Color;
import java.awt.Image;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.nio.file.FileSystems;
import java.nio.file.Path;
import javax.imageio.ImageIO;
import javax.swing.*;

public class CellPanel extends JPanel{
	
	private final Color blueColor = new Color(99, 190, 255);
	private final Color greenColor = new Color(125, 255, 147);
	private final Color redColor = new Color(255, 125, 125);
	
	
	public int x;
	public int y;
	
	public ChessPiece currentChessPiece;
	
	private JLabel imageLabel;
	private PieceColor originCellColor;
	public CellPanel(boolean isWhite, int x, int y) {
		this.x=x;
		this.y=y;
		originCellColor = isWhite ? PieceColor.WHITE : PieceColor.BLACK;
		this.setBackground(isWhite ? Color.WHITE : Color.BLACK);
	    imageLabel = new JLabel();
	    imageLabel.setVerticalAlignment(SwingConstants.CENTER);
	    imageLabel.setHorizontalAlignment(SwingConstants.CENTER);
	    this.add(imageLabel);
	    
	    this.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				GameFrame.Instance.centerPanel.OnClickCellPanel(x, y);
			}
			
		});
	}
    
	public void AddImage(ChessPiece chessPiece) {
		currentChessPiece = chessPiece;
		BufferedImage pieceImage = GetBufferedImageFromFile(chessPiece);
		Image image = pieceImage.getScaledInstance(70, 70, Image.SCALE_SMOOTH);
	    imageLabel.setIcon(new ImageIcon(image));
	    imageLabel.setVisible(true);
	}
	
	public void RemoveImage() {
		currentChessPiece = null;
		imageLabel.setIcon(null);
		imageLabel.setVisible(false);
	}
	
	public void Select() {
		this.setBackground(blueColor);
	}
	
	public void Highlight(Color color) {
	    this.setBackground(color);
	}
	public void Deselect() {
		this.setBackground(originCellColor == PieceColor.WHITE ? Color.WHITE : Color.BLACK);
	}
	
	private BufferedImage GetBufferedImageFromFile(ChessPiece chessPiece) {
		Path path = FileSystems.getDefault().getPath("").toAbsolutePath();
		String fileStr = path + "/res/";
		if(chessPiece.color == PieceColor.WHITE) {
			fileStr += "w_";
		}
		else {
			fileStr += "b_";
		}
		fileStr += chessPiece.type.toString().toLowerCase() + ".png";
		System.out.println("Đang tìm ảnh tại: " + fileStr);
		
		File file = new File(fileStr);
		
		try {
			BufferedImage bufferedImage = ImageIO.read(file);
			return bufferedImage;
		} catch (IOException e) {
			// TODO Auto-generated catch block
			System.err.println("LỖI: Không tìm thấy file ảnh tại " + fileStr);
			e.printStackTrace();
			return null;
		}
	}
	
}
