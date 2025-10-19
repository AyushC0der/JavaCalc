import java.awt.*;
import javax.swing.*;

public class Calculator extends JFrame {
    private JTextField display;
    private double num1 = 0, num2 = 0, result = 0;
    private String operator = "";
    private boolean isNewNumber = true;

    public Calculator() {
        setTitle("Calculator");
        setSize(400, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Display Panel
        display = new JTextField("0");
        display.setFont(new Font("Arial", Font.PLAIN, 24));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setEditable(false);
        display.setBackground(new Color(240, 240, 240));
        mainPanel.add(display, BorderLayout.NORTH);
        
        // Button Panel
        JPanel buttonPanel = new JPanel(new GridLayout(5, 4, 5, 5));
        buttonPanel.setBackground(new Color(200, 200, 200));
        
        String[] buttons = {
            "7", "8", "9", "/",
            "4", "5", "6", "*",
            "1", "2", "3", "-",
            "0", ".", "=", "+",
            "C", "√", "1/x", "±"
        };
        
        for (String btn : buttons) {
            JButton button = createButton(btn);
            buttonPanel.add(button);
        }
        
        mainPanel.add(buttonPanel, BorderLayout.CENTER);
        add(mainPanel);
        setVisible(true);
    }
    
    private JButton createButton(String label) {
        JButton button = new JButton(label);
        button.setFont(new Font("Arial", Font.PLAIN, 18));
        button.setFocusPainted(false);
        
        if (label.matches("[0-9]")) {
            button.setBackground(new Color(255, 255, 255));
            button.addActionListener(e -> appendNumber(label));
        } else if (label.equals(".")) {
            button.setBackground(new Color(255, 255, 255));
            button.addActionListener(e -> appendDecimal());
        } else if (label.matches("[+\\-*/]")) {
            button.setBackground(new Color(255, 165, 0));
            button.setForeground(Color.WHITE);
            button.addActionListener(e -> setOperator(label));
        } else if (label.equals("=")) {
            button.setBackground(new Color(0, 128, 0));
            button.setForeground(Color.WHITE);
            button.addActionListener(e -> calculate());
        } else if (label.equals("C")) {
            button.setBackground(new Color(220, 20, 60));
            button.setForeground(Color.WHITE);
            button.addActionListener(e -> clear());
        } else if (label.equals("√")) {
            button.setBackground(new Color(70, 130, 180));
            button.setForeground(Color.WHITE);
            button.addActionListener(e -> squareRoot());
        } else if (label.equals("1/x")) {
            button.setBackground(new Color(70, 130, 180));
            button.setForeground(Color.WHITE);
            button.addActionListener(e -> reciprocal());
        } else if (label.equals("±")) {
            button.setBackground(new Color(70, 130, 180));
            button.setForeground(Color.WHITE);
            button.addActionListener(e -> toggleSign());
        }
        
        return button;
    }
    
    private void appendNumber(String num) {
        if (isNewNumber) {
            display.setText(num);
            isNewNumber = false;
        } else {
            display.setText(display.getText() + num);
        }
    }
    
    private void appendDecimal() {
        if (isNewNumber) {
            display.setText("0.");
            isNewNumber = false;
        } else if (!display.getText().contains(".")) {
            display.setText(display.getText() + ".");
        }
    }
    
    private void setOperator(String op) {
        num1 = Double.parseDouble(display.getText());
        operator = op;
        isNewNumber = true;
    }
    
    private void calculate() {
        if (operator.isEmpty()) return;
        
        num2 = Double.parseDouble(display.getText());
        
        switch (operator) {
            case "+" -> result = num1 + num2;
            case "-" -> result = num1 - num2;
            case "*" -> result = num1 * num2;
            case "/" -> result = (num2 != 0) ? num1 / num2 : 0;
        }
        
        display.setText(formatResult(result));
        operator = "";
        isNewNumber = true;
    }
    
    private void squareRoot() {
        double num = Double.parseDouble(display.getText());
        result = Math.sqrt(num);
        display.setText(formatResult(result));
        isNewNumber = true;
    }
    
    private void reciprocal() {
        double num = Double.parseDouble(display.getText());
        if (num != 0) {
            result = 1 / num;
            display.setText(formatResult(result));
            isNewNumber = true;
        }
    }
    
    private void toggleSign() {
        double num = Double.parseDouble(display.getText());
        display.setText(formatResult(-num));
        isNewNumber = true;
    }
    
    private void clear() {
        display.setText("0");
        num1 = num2 = result = 0;
        operator = "";
        isNewNumber = true;
    }
    
    private String formatResult(double num) {
        if (num == (long) num) {
            return String.valueOf((long) num);
        } else {
            return String.valueOf(num);
        }
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Calculator());
    }
}