package ui;

import javax.swing.JFrame;
import game.GamePanel;

public class Window extends JFrame {

    public Window() {

        setTitle("Caçador de Relíquias");

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setResizable(false);

        add(new GamePanel());

        pack();

        setLocationRelativeTo(null);

        setVisible(true);
    }
}