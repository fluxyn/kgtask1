package kg1;
import java.awt.*;

public class WalkingPerson {

    private int x;
    private final int baseY;

    private final int stepSpeed;
    private final int loopWidth;

    private int stepPhase = 0;     // для ног
    private int armPhase = 0;      // для рук
    private boolean armUp = true;  // направление движения рук

    public WalkingPerson(int startX, int baseY, int stepSpeed, int loopWidth) {
        this.x = startX;
        this.baseY = baseY;
        this.stepSpeed = stepSpeed;
        this.loopWidth = loopWidth;
    }

    public void update() {
        // Движение по горизонтали
        x += stepSpeed;
        if (x > loopWidth + 50) {
            x = -80;
        }


        stepPhase = (stepPhase + 1) % 40;

        // Руки махание
        if (armUp) {
            armPhase++;
            if (armPhase > 12) {
                armUp = false;
            }
        } else {
            armPhase--;
            if (armPhase < -12) {
                armUp = true;
            }
        }
    }

    public void draw(Graphics2D g2d) {
        // Размеры
        int headRadius = 18;
        int bodyHeight = 40;
        int legLength = 28;
        int armLength = 24;

        int headCenterX = x;
        int headCenterY = baseY - bodyHeight - headRadius;
        int bodyTopY = baseY - bodyHeight;
        int bodyBottomY = baseY;

        // Голова
        g2d.setColor(new Color(255, 224, 189));
        g2d.fillOval(headCenterX - headRadius, headCenterY - headRadius, headRadius * 2, headRadius * 2);
        g2d.setColor(Color.BLACK);
        g2d.drawOval(headCenterX - headRadius, headCenterY - headRadius, headRadius * 2, headRadius * 2);

        // Глаза
        g2d.fillOval(headCenterX - 6, headCenterY - 2, 3, 3);
        g2d.fillOval(headCenterX + 3, headCenterY - 2, 3, 3);

        // Улыбка
        g2d.drawArc(headCenterX - 7, headCenterY + 2, 14, 8, 180, 180);

        // Тело
        g2d.setColor(new Color(30, 144, 255));
        g2d.fillRect(headCenterX - 10, bodyTopY, 20, bodyHeight);
        g2d.setColor(Color.BLACK);
        g2d.drawRect(headCenterX - 10, bodyTopY, 20, bodyHeight);

        // Ноги
        int legOffset = stepPhase <= 20 ? stepPhase - 10 : 30 - stepPhase; // вперёд-назад
        int leftLegX = headCenterX - 6;
        int rightLegX = headCenterX + 6;

        g2d.drawLine(leftLegX, bodyBottomY, leftLegX - legOffset, bodyBottomY + legLength);
        g2d.drawLine(rightLegX, bodyBottomY, rightLegX + legOffset, bodyBottomY + legLength);

        // Руки
        int armY = bodyTopY + 10;
        int leftArmX1 = headCenterX - 10;
        int rightArmX1 = headCenterX + 10;

        g2d.drawLine(leftArmX1, armY,
                leftArmX1 - armLength, armY - armPhase);
        g2d.drawLine(rightArmX1, armY,
                rightArmX1 + armLength, armY + armPhase);
    }
}
