package com.natixis.example.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.natixis.example.model.Order;
import com.natixis.example.repository.OrderRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository repository;
    private final StockService stockService;
    private final NotificationService notificationService;

    private void updateStock(Order order) {
        stockService.updateStock(order);
    }

    private void sendNotification(Integer clientId) {
        notificationService.notify(clientId);
    }

    @Transactional
    public void save(Order order) {
        repository.save(order);
    }

    public void order(Order order) {
        save(order);
        updateStock(order);
        sendNotification(order.getClientId());
    }

    public List<Order> getAllOrders() {
        return repository.findAll();
    }
}
