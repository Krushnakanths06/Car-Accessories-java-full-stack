package com.carparts.controller;

import com.carparts.model.Order;
import com.carparts.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = {"http://localhost:1230", "http://127.0.0.1:1230", "http://localhost:3000", "http://127.0.0.1:5500"})
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping
    public ResponseEntity<String> createOrder(@RequestBody Order order) {
        try {
            System.out.println("Received order on port 1230: " + order);
            
            // Validate required fields
            if (order.getName() == null || order.getName().trim().isEmpty()) {
                return new ResponseEntity<>("Name is required", HttpStatus.BAD_REQUEST);
            }
            if (order.getAddress() == null || order.getAddress().trim().isEmpty()) {
                return new ResponseEntity<>("Address is required", HttpStatus.BAD_REQUEST);
            }
            if (order.getQuantity() == null || order.getQuantity() < 1) {
                return new ResponseEntity<>("Valid quantity is required", HttpStatus.BAD_REQUEST);
            }
            if (order.getPartname() == null || order.getPartname().trim().isEmpty()) {
                return new ResponseEntity<>("Part name is required", HttpStatus.BAD_REQUEST);
            }
            
            boolean saved = orderService.createOrder(order);
            if (saved) {
                System.out.println("Order saved successfully on port 1230!");
                return new ResponseEntity<>("Order placed successfully!", HttpStatus.CREATED);
            } else {
                return new ResponseEntity<>("Failed to save order", HttpStatus.INTERNAL_SERVER_ERROR);
            }
            
        } catch (Exception e) {
            System.err.println("Error creating order: " + e.getMessage());
            e.printStackTrace();
            return new ResponseEntity<>("Error creating order: " + e.getMessage(), 
                                      HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping
    public ResponseEntity<List<Order>> getAllOrders() {
        try {
            List<Order> orders = orderService.getAllOrders();
            System.out.println("Retrieved " + orders.size() + " orders from database on port 1230");
            return new ResponseEntity<>(orders, HttpStatus.OK);
        } catch (Exception e) {
            System.err.println("Error retrieving orders: " + e.getMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/test")
    public String test() {
        return "Backend is running on port 1230! Time: " + new java.util.Date();
    }
}