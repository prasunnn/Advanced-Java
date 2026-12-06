import javax.swing.*;
import java.awt.event.*;

public class Lab3_WindowEvents extends JFrame implements WindowListener {

    public Lab3_WindowEvents() {
        setTitle("Window Events");
        setSize(300, 200);
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        addWindowListener(this);
        setVisible(true);
    }

    public void windowOpened(WindowEvent e) {
        JOptionPane.showMessageDialog(this, "Window is opened");
    }

    public void windowIconified(WindowEvent e) {
        JOptionPane.showMessageDialog(this, "Window is minimized");
    }

    public void windowDeiconified(WindowEvent e) {
        JOptionPane.showMessageDialog(this, "Window is restored");
    }

    public void windowClosing(WindowEvent e) {
        JOptionPane.showMessageDialog(this, "Window is closing");
        System.exit(0);
    }

    public void windowClosed(WindowEvent e) {
    }

    public void windowActivated(WindowEvent e) {
    }

    public void windowDeactivated(WindowEvent e) {
    }

    public static void main(String[] args) {
        new Lab3_WindowEvents();
    }
}