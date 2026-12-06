import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ColorChooser extends JFrame implements ActionListener {

    JButton btn;

    public ColorChooser() {
        setTitle("Color Chooser");
        setSize(400, 300);
        setLayout(new FlowLayout());

        btn = new JButton("Choose Color");
        btn.addActionListener(this);
        add(btn);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        Color c = JColorChooser.showDialog(this, "Pick a color", Color.WHITE);
        if (c != null) {
            getContentPane().setBackground(c);
        }
    }

    public static void main(String[] args) {
        new ColorChooser();
    }
}