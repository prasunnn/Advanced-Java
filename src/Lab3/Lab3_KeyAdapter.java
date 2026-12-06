import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Lab3_KeyAdapter extends JFrame {

    JLabel lbl;

    public Lab3_KeyAdapter() {
        setTitle("Sample shapes...");
        setSize(400, 250);
        setLayout(new FlowLayout(FlowLayout.LEFT));
        getContentPane().setBackground(Color.BLUE);

        lbl = new JLabel("Press any key on keyboard...");
        lbl.setForeground(Color.WHITE);
        add(lbl);

        addKeyListener(new KeyAdapter() {
            public void keyPressed(KeyEvent e) {
                lbl.setText("Key pressed: " + KeyEvent.getKeyText(e.getKeyCode()));
            }

            public void keyReleased(KeyEvent e) {
                lbl.setText("Key released: " + KeyEvent.getKeyText(e.getKeyCode()));
            }
        });

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args) {
        new Lab3_KeyAdapter();
    }
}