import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.*;

public class ChatForm extends JFrame implements ActionListener {

    JMenuBar menuBar;
    JMenu mFile, mView, mSettings, mHelp;
    JTextArea chatArea;
    JPanel chatPanel;
    JLabel lblEnter;
    JTextField txtEnter;
    JButton btnSend, btnReset;

    public ChatForm() {
        setTitle("Chat Frame");
        setSize(600, 450);
        setLayout(new BorderLayout());

        menuBar = new JMenuBar();
        mFile = new JMenu("File");
        mView = new JMenu("View");
        mSettings = new JMenu("Settings");
        mHelp = new JMenu("Help");
        menuBar.add(mFile);
        menuBar.add(mView);
        menuBar.add(mSettings);
        menuBar.add(mHelp);
        setJMenuBar(menuBar);

        chatArea = new JTextArea();
        chatArea.setEditable(false);
        add(new JScrollPane(chatArea), BorderLayout.CENTER);

        chatPanel = new JPanel();
        chatPanel.setBorder(new TitledBorder("Chat"));
        lblEnter = new JLabel("Enter Text");
        txtEnter = new JTextField(20);
        btnSend = new JButton("Send");
        btnReset = new JButton("Reset");
        btnSend.addActionListener(this);
        btnReset.addActionListener(this);
        chatPanel.add(lblEnter);
        chatPanel.add(txtEnter);
        chatPanel.add(btnSend);
        chatPanel.add(btnReset);
        add(chatPanel, BorderLayout.SOUTH);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnSend) {
            chatArea.append(txtEnter.getText() + "\n");
            txtEnter.setText("");
        } else if (e.getSource() == btnReset) {
            txtEnter.setText("");
            chatArea.setText("");
        }
    }

    public static void main(String[] args) {
        new ChatForm();
    }
}