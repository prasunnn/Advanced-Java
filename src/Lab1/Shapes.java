import javax.swing.*;
import java.awt.*;

public class Shapes extends JFrame {

    public Shapes() {
        setTitle("Shapes");
        setSize(400, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void paint(Graphics g) {
        super.paint(g);

        // lines
        g.drawLine(50, 60, 200, 60);
        g.drawLine(50, 80, 200, 130);

        // rectangles
        g.setColor(Color.BLUE);
        g.drawRect(50, 150, 100, 60);
        g.fillRect(180, 150, 100, 60);

        // oval
        g.setColor(Color.RED);
        g.drawOval(50, 240, 120, 60);

        // circle
        g.setColor(Color.GREEN);
        g.fillOval(200, 240, 80, 80);
    }

    public static void main(String[] args) {
        new Shapes();
    }
}