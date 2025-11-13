package kg1;

import javax.swing.*;

public class ForestFrame extends JFrame {

    public static final int WIDTH = 900;
    public static final int HEIGHT = 600;

    public ForestFrame() {
        setSize(WIDTH, HEIGHT);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        ForestPanel panel = new ForestPanel(WIDTH, HEIGHT);
        add(panel);
    }
}
