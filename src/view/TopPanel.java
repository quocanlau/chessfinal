package view;

import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;

import controller.GameController;

public class TopPanel extends JPanel {
    public TopPanel(GameController gameController) {
        JButton btnNewGame = new JButton("New Game");
        JButton btnSave = new JButton("Save");
        JButton btnHistory = new JButton("History");

        btnNewGame.setPreferredSize(new Dimension(100, 50));
        btnSave.setPreferredSize(new Dimension(100, 50));
        btnHistory.setPreferredSize(new Dimension(100, 50));

        btnNewGame.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                gameController.resetGame();
            }
        });

        btnSave.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                gameController.saveProgress();
            }
        });

        btnHistory.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                gameController.showMoveHistory();
            }
        });

        this.add(btnNewGame);
        this.add(btnSave);
        this.add(btnHistory);
    }
}
