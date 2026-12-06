import javax.swing.*;
import java.awt.event.*;

public class RegisterForm extends JFrame implements ActionListener {

    JLabel lblName, lblPassword, lblCountry, lblGender, lblLevel, lblPackage;
    JTextField txtName;
    JPasswordField txtPassword;
    JComboBox<String> cmbCountry;
    JCheckBox chkMale, chkFemale;
    JList<String> lstLevel;
    JRadioButton rbStandard, rbPremium;
    ButtonGroup bg;
    JButton btnSubmit;

    public RegisterForm() {
        setTitle("Register Form...");
        setSize(450, 420);
        setLayout(null);

        lblName = new JLabel("Name");
        lblName.setBounds(40, 30, 120, 25);
        add(lblName);
        txtName = new JTextField();
        txtName.setBounds(230, 30, 140, 25);
        add(txtName);

        lblPassword = new JLabel("Password");
        lblPassword.setBounds(40, 70, 120, 25);
        add(lblPassword);
        txtPassword = new JPasswordField();
        txtPassword.setBounds(230, 70, 140, 25);
        add(txtPassword);

        lblCountry = new JLabel("Select Country");
        lblCountry.setBounds(40, 110, 120, 25);
        add(lblCountry);
        String[] countries = {"Nepal", "India", "China", "USA"};
        cmbCountry = new JComboBox<>(countries);
        cmbCountry.setBounds(230, 110, 140, 25);
        add(cmbCountry);

        lblGender = new JLabel("Gender");
        lblGender.setBounds(40, 150, 120, 25);
        add(lblGender);
        chkMale = new JCheckBox("Male");
        chkMale.setBounds(230, 150, 70, 25);
        add(chkMale);
        chkFemale = new JCheckBox("Female");
        chkFemale.setBounds(305, 150, 80, 25);
        add(chkFemale);

        lblLevel = new JLabel("Select Level");
        lblLevel.setBounds(40, 190, 120, 25);
        add(lblLevel);
        String[] levels = {"Schooling", "Intermediate", "Bachelors", "Masters"};
        lstLevel = new JList<>(levels);
        JScrollPane sp = new JScrollPane(lstLevel);
        sp.setBounds(230, 190, 140, 70);
        add(sp);

        lblPackage = new JLabel("Select package");
        lblPackage.setBounds(40, 285, 120, 25);
        add(lblPackage);
        rbStandard = new JRadioButton("Standard");
        rbStandard.setBounds(230, 285, 80, 25);
        add(rbStandard);
        rbPremium = new JRadioButton("Premium");
        rbPremium.setBounds(315, 285, 80, 25);
        add(rbPremium);
        bg = new ButtonGroup();
        bg.add(rbStandard);
        bg.add(rbPremium);

        btnSubmit = new JButton("Submit");
        btnSubmit.setBounds(180, 335, 90, 30);
        btnSubmit.addActionListener(this);
        add(btnSubmit);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        String gender = "";
        if (chkMale.isSelected()) {
            gender = gender + "Male ";
        }
        if (chkFemale.isSelected()) {
            gender = gender + "Female";
        }

        String pack = "";
        if (rbStandard.isSelected()) {
            pack = "Standard";
        } else if (rbPremium.isSelected()) {
            pack = "Premium";
        }

        String data = "Name: " + txtName.getText() + "\n"
                + "Password: " + new String(txtPassword.getPassword()) + "\n"
                + "Country: " + cmbCountry.getSelectedItem() + "\n"
                + "Gender: " + gender + "\n"
                + "Level: " + lstLevel.getSelectedValue() + "\n"
                + "Package: " + pack;

        JFrame f2 = new JFrame("Entered Data");
        f2.setSize(300, 250);
        JTextArea area = new JTextArea(data);
        area.setEditable(false);
        f2.add(area);
        f2.setVisible(true);
    }

    public static void main(String[] args) {
        new RegisterForm();
    }
}