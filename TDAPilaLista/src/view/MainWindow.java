package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;
import java.util.Map;
import controller.NotationConverter;
import controller.NotationConverter.EvaluationResult;

public class MainWindow extends JFrame {
    private JTextArea textArea;
    private JTextField inputField;
    private JButton[] numberButtons;
    private JButton[] operatorButtons;
    private JButton convertToPostfixBtn;
    private JButton evaluatePostfixBtn;
    private JButton convertToPrefixBtn;
    private JButton clearBtn;
    private JButton backspaceBtn;

    public MainWindow() {
        setTitle("Calculator - Prefix/Postfix Notation / Calculadora - Notación Prefija/Postfija");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 500);
        setLocationRelativeTo(null);
        setResizable(false);

        initializeComponents();
        setupLayout();
        setupEventListeners();
    }

    private void initializeComponents() {
        // Input field
        inputField = new JTextField();
        inputField.setFont(new Font("Arial", Font.BOLD, 18));
        inputField.setHorizontalAlignment(JTextField.RIGHT);

        // Text area for results
        textArea = new JTextArea();
        textArea.setFont(new Font("Consolas", Font.PLAIN, 12));
        textArea.setEditable(false);
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);

        // Number buttons (1-9)
        numberButtons = new JButton[10];
        for (int i = 0; i < 10; i++) {
            numberButtons[i] = new JButton(String.valueOf(i));
            numberButtons[i].setFont(new Font("Arial", Font.BOLD, 14));
            numberButtons[i].setBackground(new Color(240, 240, 240));
        }

        // Operator buttons
        String[] operators = {"+", "-", "*", "/", "^", "(", ")", "A", "B", "C"};
        operatorButtons = new JButton[operators.length];
        for (int i = 0; i < operators.length; i++) {
            operatorButtons[i] = new JButton(operators[i]);
            operatorButtons[i].setFont(new Font("Arial", Font.BOLD, 14));
            operatorButtons[i].setBackground(new Color(200, 220, 255));
        }

        // Functional buttons
        convertToPostfixBtn = new JButton("Convert to Postfix / Convertir a Postfija");
        convertToPostfixBtn.setBackground(new Color(144, 238, 144));
        
        evaluatePostfixBtn = new JButton("Evaluate Postfix / Evaluar Postfija");
        evaluatePostfixBtn.setBackground(new Color(255, 218, 185));
        
        convertToPrefixBtn = new JButton("Convert to Prefix / Convertir a Prefija");
        convertToPrefixBtn.setBackground(new Color(221, 160, 221));
        
        clearBtn = new JButton("C");
        clearBtn.setBackground(new Color(255, 182, 193));
        
        backspaceBtn = new JButton("⌫");
        backspaceBtn.setBackground(new Color(255, 215, 0));
    }

    private void setupLayout() {
        setLayout(new BorderLayout(10, 10));

        // Top panel - input and text area
        JPanel topPanel = new JPanel(new BorderLayout(5, 5));
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 5, 10));
        
        topPanel.add(new JLabel("Infix Expression / Expresión Infija:"), BorderLayout.NORTH);
        topPanel.add(inputField, BorderLayout.CENTER);
        
        JPanel topButtons = new JPanel(new GridLayout(1, 2, 5, 5));
        topButtons.add(clearBtn);
        topButtons.add(backspaceBtn);
        topPanel.add(topButtons, BorderLayout.EAST);

        // Center panel - text area
        JPanel centerPanel = new JPanel(new BorderLayout(5, 5));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        centerPanel.add(new JLabel("Results and Steps / Resultados y Pasos:"), BorderLayout.NORTH);
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new Dimension(500, 150));
        centerPanel.add(scrollPane, BorderLayout.CENTER);

        // Bottom panel - calculator buttons
        JPanel bottomPanel = new JPanel(new BorderLayout(5, 5));
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(5, 10, 10, 10));

        // Panel for numbers and basic operators
        JPanel calculatorPanel = new JPanel(new GridLayout(4, 5, 5, 5));
        
        // Row 1: 7, 8, 9, +, -
        calculatorPanel.add(numberButtons[7]);
        calculatorPanel.add(numberButtons[8]);
        calculatorPanel.add(numberButtons[9]);
        calculatorPanel.add(operatorButtons[0]); // +
        calculatorPanel.add(operatorButtons[1]); // -
        
        // Row 2: 4, 5, 6, *, /
        calculatorPanel.add(numberButtons[4]);
        calculatorPanel.add(numberButtons[5]);
        calculatorPanel.add(numberButtons[6]);
        calculatorPanel.add(operatorButtons[2]); // *
        calculatorPanel.add(operatorButtons[3]); // /
        
        // Row 3: 1, 2, 3, ^, (
        calculatorPanel.add(numberButtons[1]);
        calculatorPanel.add(numberButtons[2]);
        calculatorPanel.add(numberButtons[3]);
        calculatorPanel.add(operatorButtons[4]); // ^
        calculatorPanel.add(operatorButtons[5]); // (
        
        // Row 4: 0, ), A, B, C
        calculatorPanel.add(numberButtons[0]);
        calculatorPanel.add(operatorButtons[6]); // )
        calculatorPanel.add(operatorButtons[7]); // A
        calculatorPanel.add(operatorButtons[8]); // B
        calculatorPanel.add(operatorButtons[9]); // C

        // Panel for functional buttons
        JPanel functionPanel = new JPanel(new GridLayout(3, 1, 5, 5));
        functionPanel.add(convertToPostfixBtn);
        functionPanel.add(evaluatePostfixBtn);
        functionPanel.add(convertToPrefixBtn);

        bottomPanel.add(calculatorPanel, BorderLayout.CENTER);
        bottomPanel.add(functionPanel, BorderLayout.EAST);

        // Add all panels to frame
        add(topPanel, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    private void setupEventListeners() {
        // Number buttons
        for (int i = 0; i < 10; i++) {
            final int number = i;
            numberButtons[i].addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    inputField.setText(inputField.getText() + number);
                }
            });
        }

        // Operator buttons
        for (int i = 0; i < operatorButtons.length; i++) {
            final String operator = operatorButtons[i].getText();
            operatorButtons[i].addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    inputField.setText(inputField.getText() + operator);
                }
            });
        }

        // Clear button
        clearBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                inputField.setText("");
                textArea.setText("");
            }
        });

        // Backspace button
        backspaceBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String currentText = inputField.getText();
                if (!currentText.isEmpty()) {
                    inputField.setText(currentText.substring(0, currentText.length() - 1));
                }
            }
        });

        // Convert to Postfix
        convertToPostfixBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String infix = inputField.getText().trim();
                if (infix.isEmpty()) {
                    showError("Please enter an infix expression / Por favor ingrese una expresión infija");
                    return;
                }
                
                try {
                    String postfix = NotationConverter.convertToPostfix(infix);
                    showResult("POSTFIX CONVERSION / CONVERSIÓN A POSTFIJA", 
                              "Infix Expression / Expresión Infija: " + infix, 
                              "Postfix Expression / Expresión Postfija: " + postfix);
                } catch (Exception ex) {
                    showError("Error converting to postfix / Error al convertir a postfija: " + ex.getMessage());
                }
            }
        });

        // Evaluate Postfix
        evaluatePostfixBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String infix = inputField.getText().trim();
                if (infix.isEmpty()) {
                    showError("Please enter an infix expression / Por favor ingrese una expresión infija");
                    return;
                }
                
                try {
                    // First convert to postfix
                    String postfix = NotationConverter.convertToPostfix(infix);
                    
                    // Get variable values
                    Map<Character, Double> values = getVariableValues(postfix);
                    if (values == null) return; // User cancelled
                    
                    // Evaluate the postfix expression
                    EvaluationResult result = NotationConverter.evaluatePostfix(postfix, values);
                    
                    // Show results
                    StringBuilder sb = new StringBuilder();
                    sb.append("=== POSTFIX EVALUATION / EVALUACIÓN POSTFIJA ===\n");
                    sb.append("Infix Expression / Expresión Infija: ").append(infix).append("\n");
                    sb.append("Postfix Expression / Expresión Postfija: ").append(postfix).append("\n\n");
                    sb.append("=== EVALUATION STEPS / PASOS DE EVALUACIÓN ===\n");
                    
                    for (String step : result.getSteps()) {
                        sb.append(step).append("\n");
                    }
                    
                    sb.append("\n✅ FINAL RESULT / RESULTADO FINAL: ").append(result.getResult());
                    
                    textArea.setText(sb.toString());
                    
                } catch (Exception ex) {
                    showError("Error evaluating postfix / Error al evaluar postfija: " + ex.getMessage());
                }
            }
        });

        // Convert to Prefix
        convertToPrefixBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String infix = inputField.getText().trim();
                if (infix.isEmpty()) {
                    showError("Please enter an infix expression / Por favor ingrese una expresión infija");
                    return;
                }
                
                try {
                    String prefix = NotationConverter.convertToPrefix(infix);
                    showResult("PREFIX CONVERSION / CONVERSIÓN A PREFIJA", 
                              "Infix Expression / Expresión Infija: " + infix, 
                              "Prefix Expression / Expresión Prefija: " + prefix);
                } catch (Exception ex) {
                    showError("Error converting to prefix / Error al convertir a prefija: " + ex.getMessage());
                }
            }
        });
    }

    // =============================
    // VIEW AUXILIARY METHODS
    // =============================
    
    private void showResult(String title, String... lines) {
        StringBuilder sb = new StringBuilder();
        sb.append("=== ").append(title).append(" ===\n");
        for (String line : lines) {
            sb.append(line).append("\n");
        }
        textArea.setText(sb.toString());
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }

    private Map<Character, Double> getVariableValues(String expression) {
        Map<Character, Double> values = new HashMap<>();
        
        // Identify variables in the expression
        for (char c : expression.toCharArray()) {
            if (Character.isLetter(c)) {
                char variable = Character.toUpperCase(c);
                if (!values.containsKey(variable)) {
                    String input = JOptionPane.showInputDialog(this, 
                        "Enter value for variable '" + variable + "' / Ingrese valor para variable '" + variable + "':", 
                        "Variable Value / Valor de Variable", 
                        JOptionPane.QUESTION_MESSAGE);
                    
                    if (input == null) {
                        return null; // User cancelled
                    }
                    
                    try {
                        double value = Double.parseDouble(input);
                        values.put(variable, value);
                    } catch (NumberFormatException e) {
                        showError("Invalid value for variable '" + variable + "' / Valor inválido para variable '" + variable + "'");
                        return null;
                    }
                }
            }
        }
        
        return values;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new MainWindow().setVisible(true);
            }
        });
    }
}