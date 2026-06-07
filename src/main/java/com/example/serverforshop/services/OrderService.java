package com.example.serverforshop.services;

import com.example.serverforshop.domen.dto.OrderCreateDTO;
import com.example.serverforshop.domen.dto.ProductCreateDTO;
import com.example.serverforshop.domen.entities.Order;
import com.example.serverforshop.domen.entities.Product;
import com.example.serverforshop.repository.OrderRepository;
import com.example.serverforshop.repository.ProductRepository;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.weaver.ast.Or;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Slf4j
@Service
public class OrderService {
    private OrderRepository orderRepository;
    private ProductRepository productRepository;

    public OrderService(OrderRepository orderRepository, ProductRepository productRepository) {
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public ResponseEntity<?> createOrder(OrderCreateDTO order) {
        List<Product> list_product = productRepository.findAllById(order.getList_products_id());
        if (list_product.size() != order.getList_products_id().size()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", "Products not found"));
        } else {
            Order newOrder = new Order();
            newOrder.setProducts(list_product);
            Order save = orderRepository.save(newOrder);
            return ResponseEntity.ok(save);
        }

    }

    public ResponseEntity<?> getOrder(Long id) {
        Order order = orderRepository.findById(id).orElse(null);
        if (order == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", "Order not found"));
        } else {
            return ResponseEntity.ok(order);
        }
    }

    public ResponseEntity<?> deleteOrder(Long id) {
        Order order = orderRepository.findById(id).orElse(null);
        if (order == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", "Order not found"));
        } else {
            orderRepository.deleteById(id);
            return ResponseEntity.ok(Map.of("response", "Order deleted successfully"));
        }
    }

    public ResponseEntity<?> putOrder(Long id, OrderCreateDTO order) {
        Order putOrder = orderRepository.findById(id).orElse(null);
        List<Product> listProduct = productRepository.findAllById(order.getList_products_id());
        if (order == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", "Order not found"));
        } else {
            putOrder.setProducts(listProduct);
            Order save = orderRepository.save(putOrder);
            return ResponseEntity.ok(save);
        }
    }
}
