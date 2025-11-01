package controller;


import java.util.ArrayList;
import java.util.List;
import Model.StackList;

public class NotationConverter {

    // =============================
    // METHOD 1: convert infix → postfix
    // =============================
    public static String convertToPostfix(String infixExpression) {
        StackList stack = new StackList();
        StringBuilder postfix = new StringBuilder();

        for (int i = 0; i < infixExpression.length(); i++) {
            char c = infixExpression.charAt(i);

            if (Character.isLetterOrDigit(c)) {
                postfix.append(c);
            } else if (isOperator(c)) {
                try {
                    while (!stack.isEmpty() &&
                           infixPriority(c) <= stackPriority((char) stack.topStack())) {
                        postfix.append(stack.popStack());
                    }
                } catch (Exception e) {}
                stack.pushStack(c);
            } else if (c == '(') {
                stack.pushStack(c);
            } else if (c == ')') {
                try {
                    while (!stack.isEmpty() && (char) stack.topStack() != '(') {
                        postfix.append(stack.popStack());
                    }
                    if (!stack.isEmpty() && (char) stack.topStack() == '(') {
                        stack.popStack(); // remove '('
                    }
                } catch (Exception e) {}
            }
        }

        // Empty stack
        try {
            while (!stack.isEmpty()) {
                postfix.append(stack.popStack());
            }
        } catch (Exception e) {}

        return postfix.toString();
    }

    // =============================
    // METHOD 2: evaluate postfix expression (adapted for GUI)
    // =============================
    public static EvaluationResult evaluatePostfix(String postfixExpression, java.util.Map<Character, Double> variableValues) {
        StackList stack = new StackList();
        List<String> steps = new ArrayList<>();
        double finalResult = 0;

        try {
            for (int i = 0; i < postfixExpression.length(); i++) {
                char c = postfixExpression.charAt(i);

                if (Character.isLetter(c)) {
                    char variable = Character.toUpperCase(c);
                    if (variableValues.containsKey(variable)) {
                        double value = variableValues.get(variable);
                        stack.pushStack(value);
                        steps.add("Variable '" + variable + "' = " + value + " → Stack");
                    } else {
                        throw new IllegalArgumentException("Value not assigned for variable: " + variable + " / Valor no asignado para variable: " + variable);
                    }
                } else if (Character.isDigit(c)) {
                    double value = Character.getNumericValue(c);
                    stack.pushStack(value);
                    steps.add("Number " + value + " → Stack / Número " + value + " → Pila");
                } else if (isOperator(c)) {
                    double b = (double) stack.popStack();
                    double a = (double) stack.popStack();
                    double result = operate(a, c, b);
                    String step = a + " " + c + " " + b + " = " + result;
                    steps.add(step);
                    stack.pushStack(result);
                }
            }

            finalResult = (double) stack.popStack();
            if (!stack.isEmpty()) {
                throw new IllegalArgumentException("Malformed expression / Expresión mal formada");
            }

        } catch (Exception e) {
            throw new IllegalArgumentException("Evaluation error / Error en evaluación: " + e.getMessage());
        }

        return new EvaluationResult(finalResult, steps);
    }

    // =============================
    // METHOD 3: convert to prefix
    // =============================
    public static String convertToPrefix(String infixExpression) {
        // Invert the expression
        String invertedInfix = invertExpression(infixExpression);
        
        // Convert to postfix the inverted expression
        String invertedPostfix = convertToPostfix(invertedInfix);
        
        // Invert the result to get prefix
        return invertExpression(invertedPostfix);
    }

    // =============================
    // CLASS FOR EVALUATION RESULTS
    // =============================
    public static class EvaluationResult {
        private final double result;
        private final List<String> steps;

        public EvaluationResult(double result, List<String> steps) {
            this.result = result;
            this.steps = steps;
        }

        public double getResult() {
            return result;
        }

        public List<String> getSteps() {
            return steps;
        }
    }

    // =============================
    // AUXILIARY METHODS
    // =============================
    private static int infixPriority(char op) {
        switch (op) {
            case '+': case '-': return 1;
            case '*': case '/': return 2;
            case '^': return 4;
            case '(': return 5;
            default: return 0;
        }
    }

    private static int stackPriority(char op) {
        switch (op) {
            case '+': case '-': return 1;
            case '*': case '/': return 2;
            case '^': return 3;
            case '(': return 0;
            default: return 0;
        }
    }

    private static boolean isOperator(char c) {
        return c == '+' || c == '-' || c == '*' || c == '/' || c == '^';
    }

    private static double operate(double a, char op, double b) {
        switch (op) {
            case '+': return a + b;
            case '-': return a - b;
            case '*': return a * b;
            case '/':
                if (b == 0) throw new ArithmeticException("Division by zero / División por cero");
                return a / b;
            case '^': return Math.pow(a, b);
            default: return 0;
        }
    }

    private static String invertExpression(String expression) {
        StringBuilder inverted = new StringBuilder();
        for (int i = expression.length() - 1; i >= 0; i--) {
            char c = expression.charAt(i);
            if (c == '(') {
                inverted.append(')');
            } else if (c == ')') {
                inverted.append('(');
            } else {
                inverted.append(c);
            }
        }
        return inverted.toString();
    }
}