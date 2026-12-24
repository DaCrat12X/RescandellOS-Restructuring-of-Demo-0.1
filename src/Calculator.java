import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class Calculator {
     String displayText = "";

     JLabel display;

    public void buttonPress(String text) {
        if (text.contains("C") || displayText.startsWith("Error")) {
            displayText = "";
            display.setText("");
            return;
        }

        displayText += text;
        display.setText(displayText);
    }

    public void equalsI(String expression) {
        try {
            double result = calculate(expression);

            if (result == (long) result) {
                displayText = String.valueOf((long) result);
            } else {
                displayText = String.valueOf(result);
            }

            display.setText(displayText);

        } catch (Exception e) {
            displayText = "Error";
            display.setText(displayText);
        }
    }

    static double calculate(String expression) {
        return new MathParser(expression).parse();
    }

    static class MathParser {
        private final String input;
        private int pos = 0;

        MathParser(String input) {
            this.input = input.replace(" ", "");
        }

        double parse() {
            double result = addition();

            if (pos != input.length()) {
                throw new RuntimeException("Invalid expression");
            }

            return result;
        }

        double addition() {
            double result = multiplication();

            while (pos < input.length()) {
                char op = input.charAt(pos);

                if (op == '+') {
                    pos++;
                    result += multiplication();
                } else if (op == '-') {
                    pos++;
                    result -= multiplication();
                } else {
                    break;
                }
            }

            return result;
        }

        double multiplication() {
            double result = number();

            while (pos < input.length()) {
                char op = input.charAt(pos);

                if (op == '*') {
                    pos++;
                    result *= number();
                } else if (op == '/') {
                    pos++;

                    double divisor = number();

                    if (divisor == 0) {
                        throw new ArithmeticException("Division by zero");
                    }

                    result /= divisor;
                } else {
                    break;
                }
            }

            return result;
        }

        double number() {
            if (pos < input.length() && input.charAt(pos) == '-') {
                pos++;
                return -number();
            }

            if (pos < input.length() && input.charAt(pos) == '(') {
                pos++;

                double result = addition();

                if (pos >= input.length() || input.charAt(pos) != ')') {
                    throw new RuntimeException("Missing bracket");
                }

                pos++;
                return result;
            }

            int start = pos;

            while (pos < input.length()) {
                char c = input.charAt(pos);

                if (Character.isDigit(c) || c == '.') {
                    pos++;
                } else {
                    break;
                }
            }

            if (start == pos) {
                throw new RuntimeException("Expected number");
            }

            return Double.parseDouble(input.substring(start, pos));
        }
    }

    public Calculator(JPanel app) {
        System.out.println("CREATE new class:"+displayText+":");

        Dimension screen = Toolkit.getDefaultToolkit()
                .getScreenSize();

        int screenWidth = screen.width + 200;
        int screenHeight = screen.height + 200;

        int windowWidth = (int) (screenWidth * 0.165);
        int windowHeight = (int) (screenHeight * 0.35) + 50;

        app.setSize(windowWidth, windowHeight);

        app.setBackground(
                Color.decode("#1E1E1E")
        );

        app.setLayout(null);
        app.setFocusable(true);

        display = new JLabel("", SwingConstants.LEFT);
        display.setOpaque(true);
        display.setBackground(Color.decode("#373737"));
        display.setForeground(Color.WHITE);
        display.setFont(new Font("Arial", Font.PLAIN, 10));

        display.setBounds(
                0,
                (int) (windowHeight * 0.02),
                (int) (windowWidth * 0.95),
                25
        );

        app.add(display);

        char[][] rows = {
                {'1', '2','3', '+'},
                {'4', '5', '6', '-'},
                {'7', '8','9', '*'},
                {'0', '.', '=', '/'},
                {'C', ' ', ' ', ' '}
        };

        for (int r = 0; r < 5; r++) {
            for (int c = 0; c < 4; c++) {

                char value = rows[r][c];

                if (value != ' ') {
                    JButton button = new JButton(String.valueOf(value));

                    button.setBackground(Color.decode("#373737"));
                    button.setForeground(Color.WHITE);
                    button.setFont(new Font("Arial", Font.PLAIN, 15));
                    button.setFocusPainted(false);
                    app.addKeyListener(new KeyAdapter() {
                        @Override
                        public void keyPressed(KeyEvent e) {
                            if (e.getKeyChar() == value) {
                                if (value == '=') {
                                    equalsI(displayText);
                                } else {
                                    buttonPress(String.valueOf(value));
                                }
                            }
                        }
                    });

                    button.setBounds(
                            c * windowWidth / 6,
                            (r + 1) * (int)(windowHeight * 0.875) / 6,
                            windowWidth / 6,
                            (int) ((windowHeight * 0.875) / 6)
                    );

                    if (value == '=') {
                        button.addActionListener(e -> equalsI(displayText));
                    } else {
                        button.addActionListener(e -> buttonPress(String.valueOf(value)));
                    }

                   app.add(button);
                }
            }
        }

        app.setVisible(true);
    }
}