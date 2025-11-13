package kg1;


import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ForestPanel extends JPanel implements ActionListener {

    private final int WIDTH;
    private final int HEIGHT;

    private static final int TIMER_DELAY = 40;
    private static final int GRASS_HEIGHT = 120;

    private final Timer timer;
    private final WalkingPerson person;
    private final Tree[] trees;

    private int grassWavePhase = 0;
    private int sunAngle = 0;

    public ForestPanel(int width, int height) {
        this.WIDTH = width;
        this.HEIGHT = height;

        setBackground(Color.WHITE);

        // Человечек идёт по поляне
        int personY = HEIGHT - GRASS_HEIGHT - 20; // уровень ног
        person = new WalkingPerson(-50, personY, 4, WIDTH);

        // Массив деревьев вдоль заднего плана
        trees = new Tree[]{
                new Tree(80, HEIGHT - GRASS_HEIGHT, 80, 70),
                new Tree(180, HEIGHT - GRASS_HEIGHT + 10, 70, 60),
                new Tree(300, HEIGHT - GRASS_HEIGHT, 90, 80),
                new Tree(420, HEIGHT - GRASS_HEIGHT + 5, 75, 65),
                new Tree(540, HEIGHT - GRASS_HEIGHT, 85, 75),
                new Tree(680, HEIGHT - GRASS_HEIGHT + 10, 70, 60),
                new Tree(800, HEIGHT - GRASS_HEIGHT, 90, 80)
        };

        timer = new Timer(TIMER_DELAY, this);
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        drawSky(g2d);
        drawSun(g2d);
        drawBackgroundForest(g2d);
        drawGrass(g2d);
        drawPerson(g2d);

    }

    // Небо
    private void drawSky(Graphics2D g2d) {
        g2d.setColor(new Color(135, 206, 235));
        g2d.fillRect(0, 0, WIDTH, HEIGHT);
    }

    // Солнце
    private void drawSun(Graphics2D g2d) {
        int r = 35;
        int cx = WIDTH - 120;
        int cy = 70;

        g2d.setColor(Color.YELLOW);
        g2d.fillOval(cx - r, cy - r, r * 2, r * 2);

        g2d.setStroke(new BasicStroke(2));
        for (int i = 0; i < 10; i++) {
            double angle = Math.toRadians(sunAngle + i * 36);
            int x1 = cx;
            int y1 = cy;
            int x2 = cx + (int) (Math.cos(angle) * 60);
            int y2 = cy + (int) (Math.sin(angle) * 60);
            g2d.drawLine(x1, y1, x2, y2);
        }
    }

    // Лес на заднем плане
    private void drawBackgroundForest(Graphics2D g2d) {
        for (Tree tree : trees) {
            tree.draw(g2d);
        }
    }

    // Трава
    private void drawGrass(Graphics2D g2d) {
        int grassTop = HEIGHT - GRASS_HEIGHT;

        // Основной зелёный слой
        g2d.setColor(new Color(34, 139, 34));
        g2d.fillRect(0, grassTop, WIDTH, GRASS_HEIGHT);

        // Волнистая линия травы
        g2d.setColor(new Color(0, 100, 0));
        for (int x = 0; x < WIDTH; x += 8) {
            int offset = (int) (Math.sin((x + grassWavePhase) * 0.05) * 4);
            g2d.drawLine(x, grassTop + offset, x, grassTop + 12 + offset);
        }

        // Кустики
        g2d.setColor(new Color(0, 128, 0));
        for (int x = 30; x < WIDTH; x += 90) {
            g2d.fillOval(x, grassTop + 40, 40, 20);
        }
    }

    private void drawPerson(Graphics2D g2d) {
        person.draw(g2d);
    }



    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == timer) {
            person.update();

            grassWavePhase += 2;
            sunAngle = (sunAngle + 1) % 360;

            repaint();
        }
    }
}
