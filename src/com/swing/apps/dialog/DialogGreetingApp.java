package com.swing.apps.dialog;

import javax.swing.*;
import java.awt.*;

/**
 * Stwórz okno dialogowe, które prosi użytkownika o podanie swojego imienia.
 * Po kliknięciu "OK" wyświetl wiadomość powitalną w głównym oknie za pomocą JOptionPane lub
 * niestandardowego okna dialogowego (JDialog). Upewnij się, że okno dialogowe można łatwo zamknąć,
 * a wprowadzone imię może być wyświetlane w głównym oknie.
 */

public class DialogGreetingApp extends JFrame implements Runnable {
    // Components
    private JLabel greetingLabel;


    public DialogGreetingApp() {
        initializeComponents();
    }

    @Override
    public void run() {
        setVisible(true);
    }

    private void initializeComponents() {
        setTitle("Greeting App");
        setSize(800,600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(5, 5));

        // Greeting Label
        greetingLabel = new JLabel("Push button",  SwingConstants.CENTER);
        greetingLabel.setFont(new Font("Arial", Font.BOLD, 20));
        add(greetingLabel, BorderLayout.CENTER);

        // Button
        JButton greetButton = new JButton("Greet");
        greetButton.setFont(new Font("Arial", Font.PLAIN, 15));
        greetButton.addActionListener(e -> showGreeting());
        add(greetButton, BorderLayout.SOUTH);
    }

    private void showGreeting() {
        // Name Panel
        String name = JOptionPane.showInputDialog(
                this,
                "What is your name? ",
                "WELCOME",
                JOptionPane.QUESTION_MESSAGE
        );

        if(name != null && !name.trim().isEmpty()){
            greetingLabel.setText("Welcome, " + name);

            JOptionPane.showMessageDialog(
                    this,
                    "Nice to meet you " + name,
                    "Greeting",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } else if (name != null) {
            JOptionPane.showMessageDialog(
                    this,
                    "Silly duck, you haven't stated your name",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                DialogGreetingApp dialog = new DialogGreetingApp();
                dialog.run();
            }
        });
    }
}
