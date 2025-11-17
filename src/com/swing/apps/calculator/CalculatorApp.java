package com.swing.apps.calculator;

import javax.swing.*;
import java.awt.*;

/**
 * Stwórz prosty interfejs kalkulatora, który zawiera przyciski z cyframi i podstawowymi operacjami
 * (dodawanie, odejmowanie, mnożenie, dzielenie). Pozwól użytkownikom wykonywać obliczenia i wyświetlać wyniki
 * w polu JTextField lub JLabel. Upewnij się, że elementy GUI są odpowiednio dostosowane pod względem rozmiaru i pozycji.
 */

public class CalculatorApp extends JFrame implements Runnable {
    // Components
    private JTextField display;
    private double num1 = 0;
    private String operator = "";
    private boolean startNew = true;

    public CalculatorApp() {
        initializeComponents();
    }

    @Override
    public void run(){ setVisible(true); }


    private void initializeComponents() {
        setTitle("Calculator");
        setSize(200,300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(5,5));

        // Display Area
        display = new JTextField("0");
        display.setEditable(false);
        display.setHorizontalAlignment(JTextField.RIGHT);
        add(display, BorderLayout.NORTH);

        // Buttons Panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(4,4,5,5));

        String[] buttons = {
                "7", "8", "9", "/",
                "4", "5", "6", "*",
                "1", "2", "3", "-",
                "0", "C", "=", "+"
        };

        for (String text : buttons) {
            JButton button = new JButton(text);
            button.addActionListener(e -> handleButton(text));
            buttonPanel.add(button);
        }
        add(buttonPanel, BorderLayout.CENTER);
    }

    private void handleButton(String text) {
        if(text.matches("[0-9]")){
            // Number
            if(startNew){
                display.setText(text);
                startNew = false;
            }else {
                display.setText(display.getText() + text);
            }
        } else if (text.equals("C")){
            // Clear
            display.setText("0");
            num1=0;
            operator = "";
            startNew = true;
        }else if (text.equals("=")){
            calculate();
        }else{
            // +, -, *, /
            num1 = Double.parseDouble(display.getText());
            operator = text;
            startNew = true;
        }
    }

    private void calculate() {
        if(operator.isEmpty()){return;}

        double num2 = Double.parseDouble(display.getText());
        double result = 0;

        switch (operator) {
            case "+":
                result = num1 + num2;
                break;
            case  "-":
                result = num1 - num2;
                break;
            case "*":
                result = num1 * num2;
                break;
            case  "/":
                if(num2 != 0){
                    result = num1 / num2;
                }else{
                    display.setText("Error - Division by Zero");
                    startNew = true;
                    return;
                }
                break;
        }

        // Display result
        if (result == (int) result){
            display.setText(String.valueOf((int) result));
        }else {
            display.setText(String.valueOf(result));
        }
        startNew = true;
        operator = "";
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable(){
            @Override
            public void run(){
                CalculatorApp app = new CalculatorApp();
                app.run();
            }
        });
    }
}
