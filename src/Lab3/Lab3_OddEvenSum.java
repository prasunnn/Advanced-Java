import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Lab3_OddEvenSum extends JFrame {

    JLabel lblEnter, lblResult;
    JTextField txtNumber;

    public Lab3_OddEvenSum() {
        setTitle("Odd Even Sum");
        setSize(350, 150);
        setLayout(new FlowLayout());

        lblEnter = new JLabel("Enter a number:");
        txtNumber = new JTextField(10);
        lblResult = new JLabel("Result will be shown here");

        add(lblEnter);
        add(txtNumber);
        add(lblResult);

        txtNumber.addKeyListener(new KeyAdapter() {
            public void keyPressed(KeyEvent e) {
                int n = getNumber();
                int sum = 0;
                for (int i = 1; i <= n; i += 2) {
                    sum = sum + i;
                }
                lblResult.setText("Sum of odd numbers = " + sum);
            }

            public void keyReleased(KeyEvent e) {
                int n = getNumber();
                int sum = 0;
                for (int i = 2; i <= n; i += 2) {
                    sum = sum + i;
                }
                lblResult.setText("Sum of even numbers = " + sum);
            }
        });

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    int getNumber() {
        try {
            return Integer.parseInt(txtNumber.getText());
        } catch (NumberFormatException ex) {
            return 0;
        }
    }

    public static void main(String[] args) {
        new Lab3_OddEvenSum();
    }
}