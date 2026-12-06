package com.example.insw.view;

import javax.swing.*;
import com.example.insw.model.Order;
import java.awt.*;

public class MainView extends JFrame {
    private CardLayout cardLayout = new CardLayout();
    private JPanel mainPanel = new JPanel(cardLayout);

    private HomeView homeView = new HomeView();
    private OrderView searchView = new OrderView();
    private CreateView createView = new CreateView();

    public MainView() {
        setTitle("Order Management");
        setIconImage(new ImageIcon(getClass().getResource("/app.png")).getImage());

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // add panels
        mainPanel.add(homeView, "home");
        mainPanel.add(searchView, "search");
        mainPanel.add(createView, "create");
        add(mainPanel);

        // Navigation
        homeView.getSearchOrdersButton().addActionListener(e -> cardLayout.show(mainPanel, "search"));
        homeView.getCreateOrderButton().addActionListener(e -> cardLayout.show(mainPanel, "create"));
        searchView.getBackButton().addActionListener(e -> cardLayout.show(mainPanel, "home"));
        createView.getBackButton().addActionListener(e -> cardLayout.show(mainPanel, "home"));

        cardLayout.show(mainPanel, "home");

        pack();
        setVisible(true);
    }

    public String getSearchId() {
        // ...
        return searchView.getSearchId();
    }

    public JButton getSearchButton() {
        // ...
        return searchView.getSearchButton();
    }

    public void displayOrderID(String[] id) {
        searchView.displayOrderID(id);

    }

    public void displayOrder(Order order, double rate) {
        searchView.displayOrder(order, rate);
    }

    public OrderView getOrderView() {
        return searchView;
    }

    public CreateView getCreateOrderView() {
        return createView;
    }

    public HomeView getHomeView() {
        return homeView;
    }
}
