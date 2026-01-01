// src/ui/GameFrame.java
package ui;

import model.MapGrid;
import model.Player;

import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.BorderLayout;

public class GameFrame {
    private final MapGrid map;
    private final Player human;
    private final Player ai;

    public GameFrame(MapGrid map, Player human, Player ai) {
        this.map = map; this.human = human; this.ai = ai;
    }

    public void showUI() {
        JFrame f = new JFrame("Strategy Game (Swing)");
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        BoardPanel board = new BoardPanel(map, human, ai);
        HUDPanel hud = new HUDPanel(board, human, ai);

        f.setLayout(new BorderLayout());
        f.add(hud, BorderLayout.NORTH);
        f.add(board, BorderLayout.CENTER);

        f.pack();
        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }
}

