package kg1;

import java.awt.*;

public class Tree {

    private final int x;          // центр дерева
    private final int groundY;
    private final int trunkHeight;
    private final int crownSize;

    public Tree(int x, int groundY, int trunkHeight, int crownSize) {
        this.x = x;
        this.groundY = groundY;
        this.trunkHeight = trunkHeight;
        this.crownSize = crownSize;
    }

    public void draw(Graphics2D g2d) {
        int trunkWidth = crownSize / 5;

        // Ствол
        int trunkX = x - trunkWidth / 2;
        int trunkY = groundY - trunkHeight;

        g2d.setColor(new Color(101, 67, 33));
        g2d.fillRect(trunkX, trunkY, trunkWidth, trunkHeight);


        g2d.setColor(new Color(34, 139, 34));

        int cy = trunkY - crownSize / 2;

        // центральный эллипс
        g2d.fillOval(x - crownSize / 2, cy, crownSize, crownSize);

        // левый эллипс
        g2d.fillOval(x - crownSize / 2 - crownSize / 3, cy + crownSize / 6, crownSize, crownSize);

        // правый эллипс
        g2d.fillOval(x - crownSize / 2 + crownSize / 3, cy + crownSize / 6, crownSize, crownSize);
    }
}


