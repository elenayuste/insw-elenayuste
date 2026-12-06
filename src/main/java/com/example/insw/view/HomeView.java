package com.example.insw.view;

import javax.swing.*;
import java.awt.*;

public class HomeView extends JPanel {

    private JButton searchOrdersButton = new JButton("Search orders");
    private JButton createOrderButton = new JButton("Create order");

    public HomeView() {
        setLayout(new FlowLayout());

        add(new JLabel("Order management"));
        add(searchOrdersButton);
        add(createOrderButton);
    }

    public JButton getSearchOrdersButton() {
        return searchOrdersButton;
    }

    public JButton getCreateOrderButton() {
        return createOrderButton;
    }

}