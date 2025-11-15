package com.swing.apps.basic;

import javax.swing.*;
import java.awt.*;

/**Stwórz prostą aplikację GUI w Swing, która zawiera JFrame z tytułem, rozmiarem i opcją zamykania.
 * Wewnątrz JFrame dodaj JPanel z kilkoma komponentami: JLabel, JTextField, JPasswordField, JButton i JTextArea.
 * Pozwól użytkownikom wprowadzać tekst w polach tekstowych i wyświetlać wprowadzone dane w JTextArea po
 * kliknięciu przycisku.
 */



public class BasicSwingApp extends JFrame implements Runnable{
    // Comonents
    private JTextField textField;
    private JPasswordField passwordField;
    private JButton button;
    private JTextArea textArea;
    private JLabel label;

    public BasicSwingApp() {
        initializeComponents();
    }

    @Override
    public void run() {
        setVisible(true);
    }

    private void initializeComponents() {
        // JFrame Config
        setTitle("Basic Swing App");
        setSize(800,600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Tworzenie panelu
        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout());

        // Panel z formem
        panel.add(new JLabel("Username: "));
        textField = new JTextField(15);
        panel.add(textField);

        panel.add(new JLabel("Password: "));
        passwordField = new JPasswordField(15);
        panel.add(passwordField);

        button = new JButton("Login");
        panel.add(button);

        textArea = new JTextArea(10,30);
        panel.add(new JScrollPane(textArea));


        // buttons
        button.addActionListener(e->{
            String username = textField.getText();
            String password = new String(passwordField.getPassword());
            textArea.append("Username: " + username + "\n");
            textArea.append("Password: " + password + "\n");
        });

        add(panel);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                BasicSwingApp app = new BasicSwingApp();
                app.run();
            }
        });
    }

}
