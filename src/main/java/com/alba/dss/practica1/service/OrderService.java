package com.alba.dss.practica1.service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Service;

import com.alba.dss.practica1.model.Order;
import com.alba.dss.practica1.model.Product;

@Service
public class OrderService {

    private final List<Order> orders = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    private final ProductService productService;

    public OrderService(ProductService productService) {
        this.productService = productService;
    }

    // Registrar un pedido
    public Order createOrder(Order order) {

        double total = 0;

        for (Long productId : order.getProductIds()) {

            Product product = productService.getProductById(productId);

            if (product == null) {
                throw new IllegalArgumentException(
                        "No existe el producto con ID: " + productId
                );
            }

            total += product.getPrice();
        }

        // El servidor calcula el precio real
        order.setTotal(total);

        // Asignar identificador y fecha
        order.setId(idGenerator.getAndIncrement());

        orders.add(order);

        return order;
    }

    // Obtener todos los pedidos
    public List<Order> getAllOrders() {
        return orders;
    }
}