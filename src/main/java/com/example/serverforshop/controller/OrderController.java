package com.example.serverforshop.controller;

import com.example.serverforshop.domen.dto.OrderCreateDTO;
import com.example.serverforshop.domen.entities.Order;
import com.example.serverforshop.services.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class OrderController {
    private OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/orders")
    public List<Order> getAllOrders() {
        return orderService.getAllOrders();
    }

    @PostMapping("/order/create")
    public ResponseEntity<?> createOrder(@RequestBody OrderCreateDTO order) {
        return orderService.createOrder(order);
    }

    @GetMapping("/orders/get/{id}")
    public ResponseEntity<?> getOrder(@PathVariable Long id) {
        return orderService.getOrder(id);
    }

    @DeleteMapping("/orders/delete/{id}")
    public ResponseEntity<?> deleteOrder(@PathVariable Long id) {
        return orderService.deleteOrder(id);
    }

    @PutMapping("/orders/put/{id}")
    public ResponseEntity<?> putOrder(@PathVariable Long id, @RequestBody OrderCreateDTO order) {
        return orderService.putOrder(id, order);
    }
}
