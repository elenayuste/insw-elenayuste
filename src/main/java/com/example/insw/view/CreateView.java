package com.example.insw.view;

import javax.swing.*;
import java.awt.*;

public class CreateView extends JPanel {

    private JButton backButton = new JButton("Back");
    // Fields
    private JTextField nameField = new JTextField(10);
    private JTextField quantityField = new JTextField(10);
    private JTextField unitPriceField = new JTextField(10);
    private JTextField discountField = new JTextField(10);

    // Buttons
    private JButton addArticleButton = new JButton("Add article");
    private JButton saveOrderButton = new JButton("Save order");

    private JTextArea articlesArea = new JTextArea(5, 40);

    public CreateView() {
        setLayout(new FlowLayout());

        add(new JLabel("Create order"));

        // Article fields
        add(new JLabel("Name:"));
        add(nameField);

        add(new JLabel("Quantity:"));
        add(quantityField);

        add(new JLabel("Unit price:"));
        add(unitPriceField);

        add(new JLabel("Discount (%):"));
        add(discountField);

        // Add article button
        add(addArticleButton);

        // Display articles
        articlesArea.setEditable(false);
        add(new JScrollPane(articlesArea));

        // Buttons
        add(saveOrderButton);
        add(backButton);
    }

    public String getArticleName() {
        return nameField.getText();
    }

    public String getQuantity() {
        return quantityField.getText();
    }

    public String getUnitPrice() {
        return unitPriceField.getText();
    }

    public String getDiscount() {
        return discountField.getText();
    }

    public JButton getAddArticleButton() {
        return addArticleButton;
    }

    public JButton getSaveOrderButton() {
        return saveOrderButton;
    }

    public JButton getBackButton() {
        return backButton;
    }

    public void displayArticle(String article) {
        articlesArea.append(article + "\n");
    }

    public void displayMessage(String message) {
        JOptionPane.showMessageDialog(this, message);
    }

    public void clearArticleFields() {
        nameField.setText("");
        quantityField.setText("");
        unitPriceField.setText("");
        discountField.setText("");
    }

    public void clearOrderForm() {
        articlesArea.setText("");
        clearArticleFields();
    }
}