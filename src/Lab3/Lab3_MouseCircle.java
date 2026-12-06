import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class Lab3_MouseCircle extends JFrame {

    ArrayList<Point> points = new ArrayList<>();

    public Lab3_MouseCircle() {
        setTitle("Click your mouse...");
        setSize(300, 300);

        addMouseListener(new MouseAdapter() {
            public void mousePressed(MouseEvent e) {
                points.add(e.getPoint());
                repaint();
            }
        });

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void paint(Graphics g) {
        super.paint(g);
        g.setColor(Color.BLUE);
        for (Point p : points) {
            g.fillOval(p.x - 10, p.y - 10, 20, 20);
        }
    }

    public static void main(String[] args) {
        new Lab3_MouseCircle();
    }
}