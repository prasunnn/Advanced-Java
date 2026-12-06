import javax.swing.*;
import java.awt.*;

public class Texts extends JFrame {

    public Texts() {
        setTitle("Texts with Fonts");
        setSize(500, 350);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void paint(Graphics g) {
        super.paint(g);

        g.setFont(new Font("Serif", Font.BOLD, 24));
        g.drawString("This is Serif Bold text", 50, 90);

        g.setFont(new Font("SansSerif", Font.ITALIC, 22));
        g.drawString("This is SansSerif Italic text", 50, 140);

        g.setFont(new Font("Monospaced", Font.BOLD + Font.ITALIC, 20));
        g.drawString("This is Monospaced Bold Italic text", 50, 190);

        g.setFont(new Font("Arial", Font.PLAIN, 26));
        g.drawString("This is Arial Plain text", 50, 240);
    }

    public static void main(String[] args) {
        new Texts();
    }
}