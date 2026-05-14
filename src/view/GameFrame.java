package view;

import java.awt.BorderLayout;
import javax.swing.*;

import controller.GameController;
import model.User;

public class GameFrame extends JFrame {
    public static GameFrame Instance;
    public TopPanel topPanel;
    public CenterPanel centerPanel;
    private GameController gameController;

    public GameFrame(User currentUser) {
        Instance = this;
        this.setTitle("Chess Simple");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(new BorderLayout());
        this.setSize(640, 680);
        this.setLocationRelativeTo(null);

        this.centerPanel = new CenterPanel();
        this.gameController = new GameController(centerPanel, currentUser);
        this.topPanel = new TopPanel(gameController);
        this.centerPanel.setGameController(gameController);

        this.getContentPane().add(topPanel, BorderLayout.NORTH);
        this.getContentPane().add(centerPanel, BorderLayout.CENTER);
        this.revalidate();
        this.repaint();
        this.setVisible(true);
    }
}
