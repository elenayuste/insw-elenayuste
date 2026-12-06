package com.example.insw.controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.example.insw.Main;
import com.example.insw.model.Order;
import com.example.insw.Searcher;
import com.example.insw.view.MainView;
import com.example.insw.view.OrderView;
import com.example.insw.service.*;
import com.example.insw.repository.OrderRepository;

public class OrderController {

    private static final Logger log = LoggerFactory.getLogger(OrderController.class);
    private OrderRepository repository = new OrderRepository();

    // Atributo de clase OrderView
    OrderView view;
    // Lista de orders
    List<Order> orders;
    // Atributo de clase Searcher
    Searcher searcher;

    // Atributo de la clase ExchangeRate
    ExchangeRate exchangeRate;

    public OrderController(OrderView view, List<Order> orders) {
        // Initialize attributes
        this.view = view;
        this.orders = orders;
        this.searcher = new Searcher();
        view.displayOrderID(getOrderId());

        this.exchangeRate = new ExchangeRate();

        // Adding action listener to the search button, call searchOrder on click
        // ...
        view.getSearchButton().addActionListener(e -> searchOrder());
        view.getSearchButton().addActionListener(e -> searchOrder());
        view.getDeleteButton().addActionListener(e -> deleteOrder());
    }

    private String[] getOrderId() {
        String[] ordersId = new String[orders.size()];
        for (int i = 0; i < orders.size(); i++) {
            ordersId[i] = orders.get(i).getId();
        }
        return ordersId;
    }

    public void refreshOrderList() {
        view.displayOrderID(getOrderId());
    }

    private void searchOrder() {
        String id = view.getSearchId();

        // ... display order if found, else display "Order not found."
        for (Order order : orders) {
            if (order.getId().equals(id)) {
                try {
                    // Obtener tipo de cambio de la API
                    view.displayOrder(order, exchangeRate.getExchangeRate());

                } catch (Exception e) {
                    // Gestionar posibles errores
                    log.error("Error al obtener el tipo de cambio", e);
                    view.displayOrder(order, Double.NaN);
                }

                return;
            }
        }

        view.displayOrder(null, Double.NaN);
    }

    private void deleteOrder() {

        String id = view.getSearchId().trim();

        for (int i = 0; i < orders.size(); i++) {

            Order order = orders.get(i);

            if (order.getId().equals(id)) {

                // Confirm deletion
                if (!view.confirmDelete(id)) {
                    return;
                }

                // Remove order from the list
                orders.remove(i);

                try {
                    // Save updated orders in JSON
                    repository.saveOrders(orders);

                } catch (Exception e) {

                    // Restore order if saving fails
                    orders.add(i, order);

                    log.error("Error deleting order", e);
                    view.displayMessage("Error deleting order.");
                    return;
                }

                // Update available orders
                refreshOrderList();

                // Clear search fields
                view.clearSearch();

                log.debug("Deleted order: {}", id);

                view.displayMessage(
                        "Order " + id + " deleted successfully.");

                return;
            }
        }

        view.displayMessage("Order not found.");
    }
}
