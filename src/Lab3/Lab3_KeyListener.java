import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Lab3_KeyListener extends JFrame implements KeyListener {

    JLabel lbl;

    public Lab3_KeyListener() {
        setTitle("Sample shapes...");
        setSize(400, 250);
        setLayout(new FlowLayout(FlowLayout.LEFT));
        getContentPane().setBackground(Color.BLUE);

        lbl = new JLabel("Press any key on keyboard...");
        lbl.setForeground(Color.WHITE);
        add(lbl);

        addKeyListener(this);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void keyTyped(KeyEvent e) {
        lbl.setText("Key typed: " + e.getKeyChar());
    }

    public void keyPressed(KeyEvent e) {
    }

    public void keyReleased(KeyEvent e) {
    }

    public static void main(String[] args) {
        new Lab3_KeyListener();
    }
}