package com.swing.apps.dynamic;

import javax.swing.*;
import java.awt.*;

/**
 * W Twoim interfejsie Swing umożliw użytkownikom dynamiczną zmianę koloru, rozmiaru i pozycji komponentów.
 * Dodaj przyciski, które, po kliknięciu, zmienią kolor określonego komponentu, zmienią jego rozmiar lub
 * przesuną wewnątrz JFrame. Możesz użyć JDialog lub JOptionPane do pobierania od użytkownika informacji
 * (np. wyboru koloru).
 */

public class DynamicComponentsApp extends JFrame implements Runnable {

    private JButton targetButton;

    public DynamicComponentsApp() {
        initializeComponents();
    }

    @Override
    public void run() {
        setVisible(true);
    }

    private void initializeComponents() {
        setTitle("Dynamic Change of Components");
        setSize(800,600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10,10));

        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(null);
        centerPanel.setBackground(Color.WHITE);

        targetButton = new JButton("Edit");
        targetButton.setBounds(150,100,150,50);
        targetButton.setBackground(Color.LIGHT_GRAY);
        targetButton.setOpaque(true);
        targetButton.setBorderPainted(false);
        centerPanel.add(targetButton);

        // Control buttons
        JPanel controlPanel = new JPanel();
        controlPanel.setLayout(new FlowLayout());

        JButton colorButton = new JButton("Change Color");
        colorButton.addActionListener(e -> changeColor());
        controlPanel.add(colorButton);

        JButton biggerButton = new JButton("Bigger");
        biggerButton.addActionListener(e -> makeBigger());
        controlPanel.add(biggerButton);

        JButton smallerButton = new JButton("Smaller");
        smallerButton.addActionListener(e -> makeSmaller());
        controlPanel.add(smallerButton);

        JButton leftButton = new JButton("Left");
        leftButton.addActionListener(e -> moveLeft());
        controlPanel.add(leftButton);

        JButton rightButton = new JButton("Right");
        rightButton.addActionListener(e -> moveRight());
        controlPanel.add(rightButton);

        JButton upButton = new JButton("Up");
        upButton.addActionListener(e -> moveUp());
        controlPanel.add(upButton);

        JButton downButton = new JButton("Down");
        downButton.addActionListener(e -> moveDown());
        controlPanel.add(downButton);

        JButton resetButton = new JButton("Reset");
        resetButton.addActionListener(e -> reset());
        controlPanel.add(resetButton);

        add(centerPanel,BorderLayout.CENTER);
        add(controlPanel,BorderLayout.SOUTH);

    }

    private void changeColor() {
        Color newColor = JColorChooser.showDialog(
                this,
                "Choose Colour",
                targetButton.getBackground()
        );
        if (newColor != null) {
            targetButton.setBackground(newColor);
        }
    }
    private void makeBigger(){
        int w = targetButton.getWidth();
        int h = targetButton.getHeight();
        targetButton.setSize(w + 10,h + 10);

    }
    private void makeSmaller(){
        int w = targetButton.getWidth();
        int h = targetButton.getHeight();
        if(w > 50 && h > 50){
            targetButton.setSize(w - 10,h - 10);
        }
    }
    private void moveLeft() {
        int x = targetButton.getX();
        int y = targetButton.getY();
        targetButton.setLocation(x - 10, y);
    }
    private void moveRight() {
        int x = targetButton.getX();
        int y = targetButton.getY();
        targetButton.setLocation(x + 10, y);
    }
    private void moveUp() {
        int x = targetButton.getX();
        int y = targetButton.getY();
        targetButton.setLocation(x, y-10);
    }
    private void moveDown() {
        int x = targetButton.getX();
        int y = targetButton.getY();
        targetButton.setLocation(x, y + 10);
    }
    private void reset() {
        targetButton.setBounds(150, 100, 150, 50);
        targetButton.setBackground(Color.LIGHT_GRAY);
    }


    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                DynamicComponentsApp app = new DynamicComponentsApp();
                app.run();
            }
        });
    }

}
