package A17BasicGUI;

import javax.swing.*;
import java.awt.*;

public class Calculator {
    public static void main(String[] args) {
        JFrame CalculatorGUI = new JFrame("JavaCalc");
        CalculatorGUI.setSize(300, 400);
        CalculatorGUI.setLayout(new BorderLayout());
        CalculatorGUI.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTextField enterNums = new JTextField();
        enterNums.setFont(new Font("Arial", Font.BOLD, 24));
        CalculatorGUI.add(enterNums, BorderLayout.NORTH);

        JPanel keypadPanel = new JPanel(new GridLayout(4, 4, 10, 10));
        String [] buttons = {
                "7", "8", "9", "/",
                "4", "5", "6", "*",
                "1", "2", "3", "-",
                "C", "0", "=", "+"
        };
        for (String label : buttons) {
            keypadPanel.add(new JButton(label));
        }

        // Phase 4: Add keypad to frame
        CalculatorGUI.add(keypadPanel, BorderLayout.CENTER);
        CalculatorGUI.setVisible(true);
    }
}
