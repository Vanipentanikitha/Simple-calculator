import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FullColorfulCalculator extends JFrame implements ActionListener {
    JTextField num1Field, num2Field, resultField;
    JButton addButton, subButton, mulButton, divButton, clearButton;

    public FullColorfulCalculator() {
        // Frame settings
        setTitle("Full Colorful Calculator");
        setSize(500, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout(6, 2, 10, 10));
        getContentPane().setBackground(new Color(240, 248, 255)); // Light blue

        // Labels
        JLabel num1Label = new JLabel("Enter First Number:");
        JLabel num2Label = new JLabel("Enter Second Number:");
        JLabel resultLabel = new JLabel("Result:");

        // Text fields
        num1Field = new JTextField();
        num2Field = new JTextField();
        resultField = new JTextField();
        resultField.setEditable(false);
        resultField.setBackground(new Color(230, 230, 250)); // Light purple

        // Buttons with colors
        addButton = new JButton("Add");
        addButton.setBackground(new Color(144, 238, 144)); // Light green
        addButton.addActionListener(this);

        subButton = new JButton("Subtract");
        subButton.setBackground(new Color(255, 218, 185)); // Peach
        subButton.addActionListener(this);

        mulButton = new JButton("Multiply");
        mulButton.setBackground(new Color(173, 216, 230)); // Light blue
        mulButton.addActionListener(this);

        divButton = new JButton("Divide");
        divButton.setBackground(new Color(255, 182, 193)); // Light pink
        divButton.addActionListener(this);

        clearButton = new JButton("Clear");
        clearButton.setBackground(new Color(255, 160, 122)); // Light salmon
        clearButton.addActionListener(this);

        // Adding components to frame
        add(num1Label);
        add(num1Field);
        add(num2Label);
        add(num2Field);
        add(resultLabel);
        add(resultField);
        add(addButton);
        add(subButton);
        add(mulButton);
        add(divButton);
        add(clearButton);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            double num1 = Double.parseDouble(num1Field.getText());
            double num2 = Double.parseDouble(num2Field.getText());

            if (e.getSource() == addButton) {
                resultField.setText(String.valueOf(num1 + num2));
            } else if (e.getSource() == subButton) {
                resultField.setText(String.valueOf(num1 - num2));
            } else if (e.getSource() == mulButton) {
                resultField.setText(String.valueOf(num1 * num2));
            } else if (e.getSource() == divButton) {
                if (num2 == 0) {
                    JOptionPane.showMessageDialog(this, "Cannot divide by zero!");
                } else {
                    resultField.setText(String.valueOf(num1 / num2));
                }
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers!");
        }

        if (e.getSource() == clearButton) {
            num1Field.setText("");
            num2Field.setText("");
            resultField.setText("");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            FullColorfulCalculator calc = new FullColorfulCalculator();
            calc.setVisible(true);
        });
    }
}
