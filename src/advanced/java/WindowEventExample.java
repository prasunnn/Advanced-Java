package advanced.java;
import javax.swing.JFrame;
import java.awt.event.*;
import javax.swing.JOptionPane;
public class WindowEventExample extends WindowAdapter {
    JFrame frame;
    public WindowEventExample(){
        frame = new JFrame("Window Event");
        frame.addWindowListener(this);
        frame.setSize(300,300);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
    public static void main(String [] args){
        new WindowEventExample();
    }
    public void windowIconified(WindowEvent e){
        JOptionPane.showMessageDialog(null,"Window iconified...");
    }
    public void windowDeiconified(WindowEvent e){
        JOptionPane.showMessageDialog(null,"Window Deiconified...");        
    }
    public void windowClosing(WindowEvent e){
        JOptionPane.showMessageDialog(null,"Window Closing...");        
    }
    public void windowOpened(WindowEvent e){
        JOptionPane.showMessageDialog(null,"Window Opened...");        
    }
}
