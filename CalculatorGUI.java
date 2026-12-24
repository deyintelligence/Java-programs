//-Write a GUI program in Java with three Labels – Enter the First Number,
//Enter the Second Number, Result, and three text fields for - first number, second number and
//result and four buttons - Add, Sub, multiply and reset as shown below. On clicking of any of these
//buttons, the corresponding operation should be performed with input1 and input2 and the result
//should be displayed in the result box.

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CalculatorGUI extends JFrame implements ActionListener {
    
    JLabel lblFirst, lblSecond, lblResult;
    
    JTextField txtFirst, txtSecond, txtResult;
   
    JButton btnAdd, btnSub, btnMul, btnReset;

    public CalculatorGUI() {
        
        setTitle("Simple Calculator");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(5, 2, 10, 10));

        
        lblFirst = new JLabel("Enter the First Number:");
        lblSecond = new JLabel("Enter the Second Number:");
        lblResult = new JLabel("Result:");

        txtFirst = new JTextField();
        txtSecond = new JTextField();
        txtResult = new JTextField();
        txtResult.setEditable(false);

        btnAdd = new JButton("Add");
        btnSub = new JButton("Sub");
        btnMul = new JButton("Multiply");
        btnReset = new JButton("Reset");

        
        add(lblFirst);
        add(txtFirst);
        add(lblSecond);
        add(txtSecond);
        add(lblResult);
        add(txtResult);
        add(btnAdd);
        add(btnSub);
        add(btnMul);
        add(btnReset);

       
        btnAdd.addActionListener(this);
        btnSub.addActionListener(this);
        btnMul.addActionListener(this);
        btnReset.addActionListener(this);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            double num1 = Double.parseDouble(txtFirst.getText());
            double num2 = Double.parseDouble(txtSecond.getText());

            if (e.getSource() == btnAdd) {
                txtResult.setText(String.valueOf(num1 + num2));
            } else if (e.getSource() == btnSub) {
                txtResult.setText(String.valueOf(num1 - num2));
            } else if (e.getSource() == btnMul) {
                txtResult.setText(String.valueOf(num1 * num2));
            } else if (e.getSource() == btnReset) {
                txtFirst.setText("");
                txtSecond.setText("");
                txtResult.setText("");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        new CalculatorGUI();
    }
}