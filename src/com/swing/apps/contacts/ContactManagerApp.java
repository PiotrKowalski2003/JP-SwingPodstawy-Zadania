package com.swing.apps.contacts;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Utwórz aplikację GUI do zarządzania listą kontaktów, w której użytkownicy mogą dodawać, edytować i usuwać kontakty.
 * Każdy wpis kontaktu powinien zawierać pola na imię, numer telefonu i adres e-mail.
 * Pozwól użytkownikom modyfikować lub usuwać kontakty oraz wyświetlaj listę kontaktów w obszarze przewijalnym.
 */

public class ContactManagerApp extends JFrame implements Runnable {

    private JTextField nameField;
    private JTextField emailField;
    private JTextField phoneField;
    private JTextArea contactsArea;
    private List<String> contacts;

    public ContactManagerApp()
    {
        initializeComponents();
    }

    private void initializeComponents() {
        contacts = new ArrayList<>();

        setTitle("Contact Manager");
        setSize(500,400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10,10));

        JPanel formPanel = new JPanel(new GridLayout(3,2,5,5));
        formPanel.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

        formPanel.add(new JLabel("Name:"));
        nameField = new JTextField();
        formPanel.add(nameField);

        formPanel.add(new JLabel("Email:"));
        emailField = new JTextField();
        formPanel.add(emailField);

        formPanel.add(new JLabel("Phone:"));
        phoneField = new JTextField();
        formPanel.add(phoneField);

        JPanel buttonPanel = new JPanel(new FlowLayout());

        JButton addButton = new JButton("Add");
        addButton.addActionListener(e -> addContact());
        buttonPanel.add(addButton);

        JButton removeButton = new JButton("Remove");
        removeButton.addActionListener(e -> removeContact());
        buttonPanel.add(removeButton);

        JButton clearButton = new JButton("Clear");
        clearButton.addActionListener(e -> clearFields());
        buttonPanel.add(clearButton);


        // Contacts Area
        contactsArea = new JTextArea();
        contactsArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(contactsArea);

        add(formPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

    }


    private void removeContact() {
        if(contacts.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No contacts to remove");
            return;
        }

        String[] contactArray = contacts.toArray(new String[0]);
        int index = JOptionPane.showOptionDialog(
                this,
                "Select contact to delete: ",
                "Delete contact",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                contactArray,
                contactArray[0]
        );

        if(index >= 0){
            contacts.remove(index);
            refreshDisplay();
            JOptionPane.showMessageDialog(this, "Contact has been deleted");
        }

    }

    private void addContact() {
        String name = nameField.getText().trim();
        String phone = phoneField.getText().trim();
        String email = emailField.getText().trim();

        if(name.isEmpty()){
            JOptionPane.showMessageDialog(this, "Name cannot be empty");
            return;
        }
        String contact = name + " | " + phone + " | " + email;
        contacts.add(contact);
        refreshDisplay();
        clearFields();
        JOptionPane.showMessageDialog(this, "Contact added successfully");


    }

    private void clearFields() {
        nameField.setText("");
        emailField.setText("");
        phoneField.setText("");
    }

    private void refreshDisplay() {
        contactsArea.setText("");
        contactsArea.append("----- CONTACTS -----" + "\n");

        int i=1;
        for(String contact : contacts){
            contactsArea.append(i + ". " + contact + "\n");
            i++;
        }
    }

    @Override
    public void run() {
        setVisible(true);
    }



    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                ContactManagerApp app = new ContactManagerApp();
                app.run();
            }
        });
    }
}
