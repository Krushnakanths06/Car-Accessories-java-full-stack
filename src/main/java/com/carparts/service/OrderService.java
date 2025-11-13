package com.carparts.service;

import com.carparts.model.Order;
import com.carparts.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    public boolean createOrder(Order order) {
        return orderRepository.save(order);
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public List<Order> getOrdersByPartname(String partname) {
        return orderRepository.findByPartname(partname);
    }

    public int getTotalOrders() {
        return orderRepository.count();
    }
}