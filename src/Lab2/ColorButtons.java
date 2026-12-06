import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ColorButtons extends JFrame implements ActionListener {

    JButton btnRed, btnGreen, btnBlue;

    public ColorButtons() {
        setTitle("Button in Action");
        setSize(400, 250);
        setLayout(new FlowLayout());

        btnRed = new JButton("Red color");
        btnGreen = new JButton("Green color");
        btnBlue = new JButton("Blue color");

        btnRed.addActionListener(this);
        btnGreen.addActionListener(this);
        btnBlue.addActionListener(this);

        add(btnRed);
        add(btnGreen);
        add(btnBlue);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnRed) {
            getContentPane().setBackground(Color.RED);
        } else if (e.getSource() == btnGreen) {
            getContentPane().setBackground(Color.GREEN);
        } else if (e.getSource() == btnBlue) {
            getContentPane().setBackground(Color.BLUE);
        }
    }

    public static void main(String[] args) {
        new ColorButtons();
    }
}