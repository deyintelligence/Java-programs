 //-Design a GUI application which consists of three Label named as Red,
//Green and blue, three combo boxes which will consist the value from 0 to 255 and one button
//named as show output. The user will select different values from three combo boxes. When the
//user clicks on the button, the panel background will be changed accordingly as per the value
//passed in RGB format.

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class RGBColorChooser extends JFrame implements ActionListener {
    
    JLabel lblRed, lblGreen, lblBlue;
  
    JComboBox<Integer> cmbRed, cmbGreen, cmbBlue;
    
    JButton btnShow;
    
    JPanel panel;

    public RGBColorChooser() {
       
        setTitle("RGB Color Chooser");
        setSize(500, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        
        panel = new JPanel();
        panel.setBackground(Color.WHITE);

     
        lblRed = new JLabel("Red:");
        lblGreen = new JLabel("Green:");
        lblBlue = new JLabel("Blue:");

       
        Integer[] values = new Integer[256];
        for (int i = 0; i <= 255; i++) {
            values[i] = i;
        }

        cmbRed = new JComboBox<>(values);
        cmbGreen = new JComboBox<>(values);
        cmbBlue = new JComboBox<>(values);

        
        btnShow = new JButton("Show Output");
        btnShow.addActionListener(this);

        
        JPanel controlPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        controlPanel.add(lblRed);
        controlPanel.add(cmbRed);
        controlPanel.add(lblGreen);
        controlPanel.add(cmbGreen);
        controlPanel.add(lblBlue);
        controlPanel.add(cmbBlue);
        controlPanel.add(btnShow);

       
        add(controlPanel, BorderLayout.WEST);
        add(panel, BorderLayout.CENTER);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        int r = (int) cmbRed.getSelectedItem();
        int g = (int) cmbGreen.getSelectedItem();
        int b = (int) cmbBlue.getSelectedItem();

        Color chosenColor = new Color(r, g, b);
        panel.setBackground(chosenColor);
    }

    public static void main(String[] args) {
        new RGBColorChooser();
    }
}