package com.example.insw.controller;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.example.insw.model.Article;
import com.example.insw.model.Order;
import com.example.insw.view.CreateView;

import com.example.insw.repository.OrderRepository;

public class CreateOrderController {

    private static final Logger log = LoggerFactory.getLogger(CreateOrderController.class);

    private CreateView view;
    private List<Order> orders;
    private List<Article> articles;
    private OrderRepository repository = new OrderRepository();

    public CreateOrderController(CreateView view, List<Order> orders) {
        // Initialize attributes
        this.view = view;
        this.orders = orders;
        this.articles = new ArrayList<>();

        // Action listeners
        view.getAddArticleButton().addActionListener(e -> addArticle());
        view.getSaveOrderButton().addActionListener(e -> saveOrder());
    }

    private void addArticle() {
        try {
            String name = view.getArticleName().trim();
            int quantity = Integer.parseInt(view.getQuantity());
            double unitPrice = Double.parseDouble(view.getUnitPrice());
            double discount = Double.parseDouble(view.getDiscount());

            // Validate
            if (name.isEmpty() || quantity <= 0 || !Double.isFinite(unitPrice) || unitPrice < 0
                    || !Double.isFinite(discount) || discount < 0 || discount > 100) {

                view.displayMessage("Invalid article data.");
                return;
            }

            // Create article
            Article article = new Article(name, quantity, unitPrice, discount);

            // Add article to the list
            articles.add(article);

            // Display article
            view.displayArticle(article.getName() + " x" + article.getQuantity()
                    + " @ " + article.getUnitPrice() + "€" + " (discount " + article.getDiscount()
                    + "%)");
            view.clearArticleFields();

            log.debug("Added article: {}", article.getName());

        } catch (NumberFormatException e) {
            view.displayMessage("Please enter valid numeric values.");
        }
    }

    private String generateOrderId() {
        int maxId = 0;

        for (Order order : orders) {
            int id = Integer.parseInt(order.getId().substring(1));

            if (id > maxId) {
                maxId = id;
            }
        }

        return String.format("O%03d", maxId + 1);
    }

    private void saveOrder() {

        if (articles.isEmpty()) {
            view.displayMessage(
                    "The order must contain at least one article.");
            return;
        }

        // Generate order ID
        String id = generateOrderId();

        // Create order
        Order order = new Order(id, new ArrayList<>(articles));

        // Add order to the list
        orders.add(order);

        try {
            // Save orders in JSON
            repository.saveOrders(orders);

        } catch (Exception e) {
            orders.remove(order);

            log.error("Error saving order", e);
            view.displayMessage("Error saving order.");
            return;
        }

        log.debug("Created order: {}", order.getId());

        // Clear the form
        articles.clear();
        view.clearOrderForm();

        view.displayMessage("Order " + id + " created successfully.");
    }

}