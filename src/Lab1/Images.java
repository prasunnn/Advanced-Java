import javax.swing.*;
import java.awt.*;

public class Images extends JFrame {

    Image img1, img2, img3;

    public Images() {
        setTitle("Images");
        setSize(700, 350);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // change these paths to your own image files
        img1 = Toolkit.getDefaultToolkit().getImage("C:\\images\\image1.jpg");
        img2 = Toolkit.getDefaultToolkit().getImage("C:\\images\\image2.jpg");
        img3 = Toolkit.getDefaultToolkit().getImage("C:\\images\\image3.jpg");

        setVisible(true);
    }

    public void paint(Graphics g) {
        super.paint(g);

        g.drawImage(img1, 20, 50, this);            // original size
        g.drawImage(img2, 250, 50, this);           // original size
        g.drawImage(img3, 480, 50, 150, 150, this); // specified size
    }

    public static void main(String[] args) {
        new Images();
    }
}