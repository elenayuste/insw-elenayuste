package com.example.insw.repository;

import java.io.File;
import java.util.List;

import com.example.insw.model.Order;

import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

public class OrderRepository {

    private ObjectMapper mapper = new ObjectMapper();
    private File file = new File("orders.json");

    public List<Order> loadOrders() {

        if (file.exists()) {
            return mapper.readValue(
                    file,
                    new TypeReference<List<Order>>() {
                    });
        }

        return mapper.readValue(
                getClass().getResourceAsStream("/orders.json"),
                new TypeReference<List<Order>>() {
                });
    }

    public void saveOrders(List<Order> orders) {
        mapper.writerWithDefaultPrettyPrinter()
                .writeValue(file, orders);
    }
}