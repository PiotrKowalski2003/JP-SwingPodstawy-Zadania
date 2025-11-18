package com.swing.apps.password;

import javax.swing.*;
import java.awt.*;

/**
 * Stwórz GUI do sprawdzania siły hasła.
 * Udostępnij pole tekstowe do wprowadzania haseł oraz przycisk do sprawdzania siły hasła.
 * Zaimplementuj logikę oceny siły hasła (np. długość, rodzaje znaków) i wyświetl wynik w oknie dialogowym lub na interfejsie.
 */

public class PasswordStrengthApp extends JFrame implements Runnable {
    // Constructors
    private JPasswordField passwordField;
    private JLabel resultLabel;

    public PasswordStrengthApp() {
        initializeComponents();
    }

    @Override
    public void run() {
        setVisible(true);
    }

    private void initializeComponents() {
        setTitle("Password Strength App");
        setSize(800,600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new FlowLayout(FlowLayout.CENTER, 10, 20));

        // Label
        JLabel label = new JLabel("Enter your password:");
        add(label);

        // Password Area
        passwordField = new JPasswordField(20);
        passwordField.setEchoChar((char)0);
        add(passwordField);

        // Check Button
        JButton checkButton = new JButton("Check Password");
        checkButton.addActionListener(e -> checkPassword());
        add(checkButton);

        // Results
        resultLabel = new JLabel("Enter Password ");
        resultLabel.setOpaque(true);
        resultLabel.setBackground(Color.LIGHT_GRAY);
        resultLabel.setPreferredSize(new Dimension(350, 50));
        resultLabel.setHorizontalAlignment(SwingConstants.CENTER);
        add(resultLabel);
    }

    private void checkPassword() {
        String password = new String(passwordField.getPassword());

        // Empty
        if(password.isEmpty()){
            resultLabel.setText("Password is empty");
            resultLabel.setBackground(Color.RED);
            return;
        }

        int score = 0;
        String message = "";

        //Length
        if(password.length() >= 8){
            score += 25;
        }

        // Small / Big Letters
        if(password.matches(".*[a-z].*")){
            score += 10;
        }
        if(password.matches(".*[A-Z].*")){
            score += 15;
        }

        // Numbers
        if(password.matches(".*[0-9].*")){
            score += 25;
        }

        // Special Symbols
        if(password.matches(".*[!@#$%^&*].*")){
            score += 25;
        }


        // Assessment
        if (score < 25){
            message = "Password is very poor";
            resultLabel.setBackground(Color.RED);
        } else if (score < 50) {
            message = "Password is poor";
            resultLabel.setBackground(Color.ORANGE);
        } else if (score < 75) {
            message = "Password is medium";
            resultLabel.setBackground(Color.YELLOW);
        }  else if (score < 90) {
            message = "Password is strong";
            resultLabel.setBackground(Color.GREEN);
        } else {
            message = "Password is super strong";
            resultLabel.setBackground(Color.GREEN);
        }
        resultLabel.setText(message + " (" + score + "/100)");

    }



    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                PasswordStrengthApp app = new PasswordStrengthApp();
                app.run();
            }
        });
    }
}
