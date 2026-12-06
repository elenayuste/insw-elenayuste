package com.example.insw.view;

import javax.swing.*;
import java.awt.*;
import com.example.insw.model.Order;

public class OrderView extends JPanel {

    private JTextField searchField = new JTextField(10);
    private JButton searchButton = new JButton("Search");
    private JTextArea resultArea = new JTextArea(10, 40);
    private JList<String> orderList = new JList<>();
    private JButton backButton = new JButton("Back");
    private JButton deleteButton = new JButton("Delete");

    public OrderView() {
        setLayout(new FlowLayout());

        // Add order list
        add(new JLabel("Available orders"));
        orderList.setVisibleRowCount(5);
        add(new JScrollPane(orderList));

        // Add search field
        add(new JLabel("Order ID:"));
        add(searchField);

        // Add search button
        add(searchButton);

        // Add delete button
        add(deleteButton);

        // Add result area
        add(new JScrollPane(resultArea));

        // Add back button
        add(backButton);
    }

    public String getSearchId() {
        return searchField.getText();
    }

    public JButton getSearchButton() {
        return searchButton;
    }

    public JButton getBackButton() {
        return backButton;
    }

    public JButton getDeleteButton() {
        return deleteButton;
    }

    public void displayOrderID(String[] id) {
        orderList.setListData(id);
    }

    public void displayOrder(Order order, double rate) {

        if (order != null) {
            String resultado = order.toString();

            // Convertir los importes obtenidos en Euros a Dolares
            if (Double.isFinite(rate) && rate > 0) {
                resultado += "Gross total (USD): "
                        + order.getGrossTotal() * rate + "$\n";

                resultado += "Discounted total (USD): "
                        + order.getDiscountedTotal() * rate + "$\n";
            } else {
                resultado += "Exchange rate unavailable.\n";
            }

            resultArea.setText(resultado);

        } else {
            resultArea.setText("Order not found.");
        }
    }

    public void displayMessage(String message) {
        JOptionPane.showMessageDialog(this, message);
    }

    public boolean confirmDelete(String id) {
        return JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete order " + id + "?",
                "Delete order",
                JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
    }

    public void clearSearch() {
        searchField.setText("");
        resultArea.setText("");
    }

}
