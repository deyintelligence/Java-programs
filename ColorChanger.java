//-Implement a GUI application which consists of one List Box and one
//button. The list box will have four different color names. When the user will select a color from
//the list box and click on the button, the panel color will be changed to that color.

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ColorChanger extends JFrame implements ActionListener {
   
    JList<String> colorList;
    JButton btnChange;
    JPanel panel;

    public ColorChanger() {
        
        setTitle("Color Changer");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        
        panel = new JPanel();
        panel.setBackground(Color.WHITE);

       
        String[] colors = {"Red", "Green", "Blue", "Yellow"};
        colorList = new JList<>(colors);
        colorList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

       
        btnChange = new JButton("Change Color");
        btnChange.addActionListener(this);

       
        add(new JScrollPane(colorList), BorderLayout.WEST);
        add(panel, BorderLayout.CENTER);
        add(btnChange, BorderLayout.SOUTH);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String selectedColor = colorList.getSelectedValue();
        if (selectedColor != null) {
            switch (selectedColor) {
                case "Red":
                    panel.setBackground(Color.RED);
                    break;
                case "Green":
                    panel.setBackground(Color.GREEN);
                    break;
                case "Blue":
                    panel.setBackground(Color.BLUE);
                    break;
                case "Yellow":
                    panel.setBackground(Color.YELLOW);
                    break;
            }
        } else {
            JOptionPane.showMessageDialog(this, "Please select a color!", "Warning", JOptionPane.WARNING_MESSAGE);
        }
    }

    public static void main(String[] args) {
        new ColorChanger();
    }
} 