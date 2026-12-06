package com.example.insw;

import java.io.InputStream;
import java.util.List;

import com.example.insw.controller.OrderController;
import com.example.insw.controller.CreateOrderController;
import com.example.insw.model.*;
import com.example.insw.view.MainView;

import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.example.insw.repository.OrderRepository;

public class Main {
    private static final Logger log = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {

        OrderRepository repository = new OrderRepository();

        try {
            List<Order> orders = repository.loadOrders();

            for (int i = 0; i < orders.size(); i++) {
                Order order = orders.get(i);
                log.debug("Loaded order: {}", order.getId());
            }

            // Initialize MVC
            MainView view = new MainView();
            OrderController orderController = new OrderController(view.getOrderView(), orders);

            new CreateOrderController(view.getCreateOrderView(), orders);
            view.getHomeView().getSearchOrdersButton().addActionListener(e -> orderController.refreshOrderList());

        } catch (Exception e) {
            // TODO: handle exception
            log.error("Error al leer el fichero", e);
        }

    }
}