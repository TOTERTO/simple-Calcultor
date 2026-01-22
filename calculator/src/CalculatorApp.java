import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class CalculatorApp extends JFrame implements ActionListener {
    JButton addButton, subtractButton, multiplyButton, divideButton, equalsButton, clearButton,
            num1, num2, num3, num4, num5, num6, num7, num8, num9, num0;
    JTextField numField = new JTextField(10);
    double FirstNumber, SecondNumber;
    private char operator = 0;
    private boolean number1Set = false;

    public CalculatorApp() {
        super("Simple Calculator");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(Constants.SCREEN_WIDTH, Constants.SCREEN_HEIGHT);
//        setLocationRelativeTo(null);

        try {
            Class.forName("com.formdev.flatlaf.FlatLightLaf");
            UIManager.setLookAndFeel("com.formdev.flatlaf.FlatLightLaf");
        } catch (Exception ex) {
            try {
                UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
            } catch (Exception ignored) {}
        }

        Color bg = new Color(0xF3F4F6);
        Color panelBg = new Color(0xFFFFFF);
        Color accent = new Color(0x0B7AFF); // blue accent
        Color darkText = new Color(0x111827);
        Font displayFont = new Font("Segoe UI", Font.PLAIN, 40);
        Font buttonFont = new Font("Segoe UI", Font.PLAIN, 28);

        // Create UI components and add them to the frame
        numField.setFont(displayFont);
        numField.setHorizontalAlignment(SwingConstants.RIGHT);
        numField.setEditable(false);
        numField.setBackground(panelBg);
        numField.setForeground(darkText);
        numField.setBorder(new EmptyBorder(16, 16, 16, 16));
        numField.setPreferredSize(new Dimension(300, 80));

        JPanel textPanel = new JPanel();
        textPanel.setBackground(bg);
        textPanel.setBorder(new EmptyBorder(20, 20, 10, 20));
        textPanel.setLayout(new BorderLayout());
        textPanel.add(numField, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setBounds(10, 70, 300, 300);
        buttonPanel.setLayout(new GridLayout(4, 4, 5, 5));
        buttonPanel.setBackground(Color.black);

//        addButton = new JButton("+");
//        subtractButton = new JButton("-");
//        multiplyButton = new JButton("*");
//        divideButton = new JButton("/");
//        equalsButton = new JButton("=");
//        clearButton = new JButton("C");
//
////       num0 = new JButton("0");
////        num1 = new JButton("1");
////        num2 = new JButton("2");
////        num3 = new JButton("3");
////        num4 = new JButton("4");
////        num5 = new JButton("5");
////        num6 = new JButton("6");
////        num7 = new JButton("7");
////        num8 = new JButton("8");
////        num9 = new JButton("9");
//
//        for (int i = 0; i <= 9; i++) {                              // loop to create number buttons
//            JButton button = new JButton(String.valueOf(i));        // little more optimized
//            button.setFont(buttonFont);
//            switch (i) {
//                case 0 -> num0 = button;
//                case 1 -> num1 = button;
//                case 2 -> num2 = button;
//                case 3 -> num3 = button;
//                case 4 -> num4 = button;
//                case 5 -> num5 = button;
//                case 6 -> num6 = button;
//                case 7 -> num7 = button;
//                case 8 -> num8 = button;
//                case 9 -> num9 = button;
//            }
//        }

//        buttonPanel.add(num7);
//        buttonPanel.add(num8);
//        buttonPanel.add(num9);
//        buttonPanel.add(divideButton);
//        buttonPanel.add(num4);
//        buttonPanel.add(num5);
//        buttonPanel.add(num6);
//        buttonPanel.add(multiplyButton);
//        buttonPanel.add(num1);
//        buttonPanel.add(num2);
//        buttonPanel.add(num3);
//        buttonPanel.add(addButton);
//        buttonPanel.add(num0);
//        buttonPanel.add(clearButton);
//        buttonPanel.add(equalsButton);
//        buttonPanel.add(subtractButton);

//        addButton.addActionListener(this);
//        subtractButton.addActionListener(this);
//        multiplyButton.addActionListener(this);
//        divideButton.addActionListener(this);
//        equalsButton.addActionListener(this);
//        clearButton.addActionListener(this);
//        num0.addActionListener(this);
//        num1.addActionListener(this);
//        num2.addActionListener(this);
//        num3.addActionListener(this);
//        num4.addActionListener(this);
//        num5.addActionListener(this);
//        num6.addActionListener(this);
//        num7.addActionListener(this);
//        num8.addActionListener(this);
//        num9.addActionListener(this);

        // ################## OPTIMIZED BUTTON ADDITION & LISTENERS BELOW ##################\\

        String[] buttonLabels = {
                "7", "8", "9", "/",
                "4", "5", "6", "*",
                "1", "2", "3", "+",
                "0", "C", "=", "-"
        };
        for (String label : buttonLabels) {
            JButton button = new JButton(label);
            button.setFont(buttonFont);
            switch (label) {
                case "0" -> num0 = button;
                case "1" -> num1 = button;
                case "2" -> num2 = button;
                case "3" -> num3 = button;
                case "4" -> num4 = button;
                case "5" -> num5 = button;
                case "6" -> num6 = button;
                case "7" -> num7 = button;
                case "8" -> num8 = button;
                case "9" -> num9 = button;
                case "+" -> addButton = button;
                case "-" -> subtractButton = button;
                case "*" -> multiplyButton = button;
                case "/" -> divideButton = button;
                case "=" -> equalsButton = button;
                case "C" -> clearButton = button;
            }
        }

        JButton[] buttons = {
                num7, num8, num9, divideButton,
                num4, num5, num6, multiplyButton,
                num1, num2, num3, addButton,
                num0, clearButton, equalsButton, subtractButton
        };

        for (JButton button : buttons) {
            styleButton(button, accent, panelBg, darkText);
            button.addActionListener(this);
            buttonPanel.add(button);
        }

        add(textPanel, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.CENTER);


    }

    // ////////////////////////////////\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\

    private void styleButton(JButton button, Color accent, Color panelBg, Color darkText) {
        button.setFocusPainted(false);
        button.setOpaque(true);
        button.setBorder(new RoundedBorder(12));
        button.setBackground(panelBg);
        button.setForeground(darkText);
        button.setFont(new Font("Segoe UI", Font.PLAIN, 28));
        button.setPreferredSize(new Dimension(72, 72));

        // Special styling for operators and equals
        String t = button.getText();
        if (t.equals("+") || t.equals("-") || t.equals("*") || t.equals("/") || t.equals("=")) {
            button.setBackground(accent);
            button.setForeground(Color.WHITE);
        } else if (t.equals("C")) {
            button.setBackground(new Color(0xEF4444)); // red
            button.setForeground(Color.WHITE);
        }
        // Simple hover effect
        button.addMouseListener(new MouseAdapter() {
            final Color orig = button.getBackground();
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(orig.darker());
            }
            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(orig);
            }
        });
    }

    private void handleOperator(char op) {              // '+', '-', '*', '/'
        String text = numField.getText().trim();        // get current input
        if (!text.isEmpty()) {                          // if there's input to process
            double value;                               // variable to hold parsed number
            try {                                           // attempt to parse input
                value = Double.parseDouble(text);           // parse input number
            } catch (NumberFormatException ex) {            //  catch parsing errors
                numField.setText("Error");                  // invalid number input
                return;
            }
            if (!number1Set) {
                FirstNumber = value;
                number1Set = true;
            } else {
                switch (operator) {
                    case '+':
                        FirstNumber += value;
                        break;
                    case '-':
                        FirstNumber -= value;
                        break;
                    case '*':
                        FirstNumber *= value;
                        break;
                    case '/':
                        if (value == 0) {
                            numField.setText("Error");
                            operator = 0;
                            number1Set = false;
                            return;
                        }
                        FirstNumber /= value;
                        break;
                    default:
                        FirstNumber = value;
                        break;
                }
            }
        }
        operator = op;                          // set the new operator
        numField.setText("");                   // prepare for the next entry
    }

    private void computeEquals() {
        String text = numField.getText().trim();
        if (text.isEmpty()) return;
        double value;
        try {
            value = Double.parseDouble(text);
        } catch (NumberFormatException ex) {
            numField.setText("Error, that ain't a number");
            return;
        }
        if (!number1Set) {
            numField.setText(String.valueOf(value));
            return;
        }
        switch (operator) {
            case '+':
                FirstNumber += value;
                break;
            case '-':
                FirstNumber -= value;
                break;
            case '*':
                FirstNumber *= value;
                break;
            case '/':
                if (value == 0) {
                    numField.setText("Error");
                    operator = 0;
                    number1Set = false;
                    return;
                }
                FirstNumber /= value;
                break;
            default:
                FirstNumber = value;
                break;
        }
        numField.setText(String.valueOf(FirstNumber));
        operator = 0;
        number1Set = false;
    }

    // Replace your actionPerformed operator/digit logic with:
    @Override
    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();
        if (src == addButton) {
            handleOperator('+');
        } else if (src == subtractButton) {
            handleOperator('-');
        } else if (src == multiplyButton) {
            handleOperator('*');
        } else if (src == divideButton) {
            handleOperator('/');
        } else if (src == equalsButton) {
            computeEquals();
        } else if (src == clearButton) {
            numField.setText("");
            operator = 0;
            number1Set = false;
            FirstNumber = SecondNumber = 0;
        } else if (src instanceof JButton) {
            JButton button = (JButton) src;
            String text = button.getText();
            // append digits instead of replacing
            numField.setText(numField.getText() + text);
        }
    }
}
