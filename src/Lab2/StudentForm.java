import javax.swing.*;
import java.awt.event.*;
import java.util.ArrayList;

class Student {
    String name, address, contact, faculty, level, email;

    Student(String name, String address, String contact, String faculty, String level, String email) {
        this.name = name;
        this.address = address;
        this.contact = contact;
        this.faculty = faculty;
        this.level = level;
        this.email = email;
    }
}

public class StudentForm extends JFrame implements ActionListener {

    JLabel lblTitle, lblName, lblAddress, lblContact, lblFaculty, lblLevel, lblEmail;
    JTextField txtName, txtAddress, txtContact, txtEmail;
    JComboBox<String> cmbFaculty, cmbLevel;
    JButton btnSubmit;
    ArrayList<Student> list = new ArrayList<>();

    public StudentForm() {
        setTitle("Form1");
        setSize(350, 400);
        setLayout(null);

        lblTitle = new JLabel("Student Registration Form");
        lblTitle.setBounds(90, 15, 200, 25);
        add(lblTitle);

        lblName = new JLabel("Name");
        lblName.setBounds(30, 60, 80, 25);
        add(lblName);
        txtName = new JTextField();
        txtName.setBounds(120, 60, 160, 25);
        add(txtName);

        lblAddress = new JLabel("Address");
        lblAddress.setBounds(30, 95, 80, 25);
        add(lblAddress);
        txtAddress = new JTextField();
        txtAddress.setBounds(120, 95, 160, 25);
        add(txtAddress);

        lblContact = new JLabel("Contact");
        lblContact.setBounds(30, 130, 80, 25);
        add(lblContact);
        txtContact = new JTextField();
        txtContact.setBounds(120, 130, 160, 25);
        add(txtContact);

        lblFaculty = new JLabel("Faculty");
        lblFaculty.setBounds(30, 165, 80, 25);
        add(lblFaculty);
        String[] faculties = {"Management", "Science", "Humanities"};
        cmbFaculty = new JComboBox<>(faculties);
        cmbFaculty.setBounds(120, 165, 160, 25);
        add(cmbFaculty);

        lblLevel = new JLabel("Level");
        lblLevel.setBounds(30, 200, 80, 25);
        add(lblLevel);
        String[] levels = {"Bachelors", "Masters"};
        cmbLevel = new JComboBox<>(levels);
        cmbLevel.setBounds(120, 200, 160, 25);
        add(cmbLevel);

        lblEmail = new JLabel("Email");
        lblEmail.setBounds(30, 235, 80, 25);
        add(lblEmail);
        txtEmail = new JTextField();
        txtEmail.setBounds(120, 235, 160, 25);
        add(txtEmail);

        btnSubmit = new JButton("Submit");
        btnSubmit.setBounds(120, 285, 90, 28);
        btnSubmit.addActionListener(this);
        add(btnSubmit);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        Student s = new Student(txtName.getText(), txtAddress.getText(), txtContact.getText(),
                (String) cmbFaculty.getSelectedItem(), (String) cmbLevel.getSelectedItem(),
                txtEmail.getText());
        list.add(s);

        txtName.setText("");
        txtAddress.setText("");
        txtContact.setText("");
        txtEmail.setText("");

        // display after three students are stored
        if (list.size() == 3) {
            String out = "";
            for (Student st : list) {
                out = out + "Name: " + st.name + ", Address: " + st.address
                        + ", Contact: " + st.contact + ", Faculty: " + st.faculty
                        + ", Level: " + st.level + ", Email: " + st.email + "\n";
            }
            JOptionPane.showMessageDialog(this, out);
        }
    }

    public static void main(String[] args) {
        new StudentForm();
    }
}