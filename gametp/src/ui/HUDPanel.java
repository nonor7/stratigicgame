// src/ui/HUDPanel.java
package ui;

import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import model.Player;

public class HUDPanel extends JPanel {
    private final BoardPanel board;
    private final Player human;
    private final Player ai;
    private final JLabel status = new JLabel("Ready.");
    private final JLabel resources = new JLabel();

    public HUDPanel(BoardPanel board, Player human, Player ai) {
        this.board = board; this.human = human; this.ai = ai;
        setLayout(new FlowLayout(FlowLayout.LEFT));

        JButton endTurn = new JButton("End Turn");
        JButton buildCamp = new JButton("Build Camp");
        JButton trainSoldier = new JButton("Train Soldier");
        JButton trainArcher = new JButton("Train Archer");
        JButton trainCavalry = new JButton("Train Cavalry");

        endTurn.addActionListener(e -> {
            human.onTurnStart(); // collect production + reset moves
            // naive AI turn
            ai.onTurnStart();
            status.setText("Turn advanced.");
            updateResources();
            board.repaint();
        });

        buildCamp.addActionListener(e -> {
            boolean ok = board.input().buildCamp();
            status.setText(ok ? "Training camp built." : "Cannot build.");
            updateResources(); board.repaint();
        });
        trainSoldier.addActionListener(e -> { status.setText(board.input().train("soldier") ? "Soldier trained." : "Cannot train."); updateResources(); board.repaint(); });
        trainArcher.addActionListener(e -> { status.setText(board.input().train("archer") ? "Archer trained." : "Cannot train."); updateResources(); board.repaint(); });
        trainCavalry.addActionListener(e -> { status.setText(board.input().train("cavalry") ? "Cavalry trained." : "Cannot train."); updateResources(); board.repaint(); });

        add(buildCamp); add(trainSoldier); add(trainArcher); add(trainCavalry); add(endTurn);
        add(status); add(resources);

        updateResources();
    }

    private void updateResources() {
        resources.setText(" | Resources: " + human.resources());
    }
}

