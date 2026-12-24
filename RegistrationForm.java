//-Design a registration form using Swing with following components on it –
//Label, Textbox, Text area, Checkbox, Radio button and Button, Image.

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class RegistrationForm extends JFrame {

    public RegistrationForm() {
        setTitle("Registration Form");
        setSize(500, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel lblTitle = new JLabel("User Registration Form");
        lblTitle.setBounds(150, 20, 200, 30);
        add(lblTitle);

        ImageIcon icon = new ImageIcon("user.png");
        JLabel lblImage = new JLabel(icon);
        lblImage.setBounds(180, 60, 100, 100);
        add(lblImage);

        JLabel lblName = new JLabel("Name:");
        lblName.setBounds(50, 180, 100, 30);
        add(lblName);

        JTextField txtName = new JTextField();
        txtName.setBounds(150, 180, 200, 30);
        add(txtName);

        JLabel lblAddress = new JLabel("Address:");
        lblAddress.setBounds(50, 220, 100, 30);
        add(lblAddress);

        JTextArea txtAddress = new JTextArea();
        txtAddress.setBounds(150, 220, 200, 60);
        add(txtAddress);

        JLabel lblMobile = new JLabel("Mobile:");
        lblMobile.setBounds(50, 300, 100, 30);
        add(lblMobile);

        JTextField txtMobile = new JTextField();
        txtMobile.setBounds(150, 300, 200, 30);
        add(txtMobile);

        JLabel lblDOB = new JLabel("DOB (dd/MM/yyyy):");
        lblDOB.setBounds(50, 340, 150, 30);
        add(lblDOB);

        JTextField txtDOB = new JTextField();
        txtDOB.setBounds(200, 340, 150, 30);
        add(txtDOB);

        JCheckBox chkTerms = new JCheckBox("I accept the terms and conditions");
        chkTerms.setBounds(50, 380, 300, 30);
        add(chkTerms);

        JLabel lblGender = new JLabel("Gender:");
        lblGender.setBounds(50, 420, 100, 30);
        add(lblGender);

        JRadioButton rbMale = new JRadioButton("Male");
        rbMale.setBounds(150, 420, 100, 30);
        JRadioButton rbFemale = new JRadioButton("Female");
        rbFemale.setBounds(250, 420, 100, 30);

        ButtonGroup bgGender = new ButtonGroup();
        bgGender.add(rbMale);
        bgGender.add(rbFemale);

        add(rbMale);
        add(rbFemale);

        JButton btnSubmit = new JButton("Submit");
        btnSubmit.setBounds(180, 470, 100, 40);
        add(btnSubmit);

        JLabel lblOutput = new JLabel();
        lblOutput.setBounds(50, 530, 400, 100);
        lblOutput.setVerticalAlignment(SwingConstants.TOP);
        add(lblOutput);

        btnSubmit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String name = txtName.getText();
                String address = txtAddress.getText();
                String mobile = txtMobile.getText();
                String dobStr = txtDOB.getText();
                String gender = rbMale.isSelected() ? "Male" : rbFemale.isSelected() ? "Female" : "Not Selected";

               
                if (!mobile.matches("\\d{10}")) {
                    JOptionPane.showMessageDialog(null, "Mobile number must be 10 digits!");
                    return;
                }

               
                try {
                    SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
                    sdf.setLenient(false);
                    Date dob = sdf.parse(dobStr);
                    Date cutoff = sdf.parse("01/01/2010");

                    if (!dob.before(cutoff)) {
                        JOptionPane.showMessageDialog(null, "DOB must be before 01/01/2010!");
                        return;
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Invalid DOB format! Use dd/MM/yyyy");
                    return;
                }

                if (!chkTerms.isSelected()) {
                    JOptionPane.showMessageDialog(null, "You must accept the terms and conditions!");
                    return;
                }

               
                lblOutput.setText("<html>Name: " + name + "<br/>Address: " + address +
                        "<br/>Mobile: " + mobile + "<br/>DOB: " + dobStr +
                        "<br/>Gender: " + gender + "</html>");
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new RegistrationForm();
    }
}