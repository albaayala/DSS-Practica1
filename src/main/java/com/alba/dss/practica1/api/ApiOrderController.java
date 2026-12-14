package com.alba.dss.practica1.api;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import com.alba.dss.practica1.model.Order;
import com.alba.dss.practica1.service.OrderService;

@Controller
@RequestMapping("/api/orders")
public class ApiOrderController {

    private final OrderService orderService;

    public ApiOrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    // Registrar un pedido
    @RequestMapping(method = RequestMethod.POST)
    @ResponseBody
    public ResponseEntity<Order> createOrder(@RequestBody Order order) {

    	System.out.println("HA LLEGADO UNA PETICIÓN POST DE ANDROID");
    	System.out.println("Nombre: " + order.getCustomerName());
    	System.out.println("Productos: " + order.getProductIds());
    	
    	
        if (order.getCustomerName() == null ||
            order.getCustomerName().trim().isEmpty() ||
            order.getProductIds() == null ||
            order.getProductIds().isEmpty()) {

            return ResponseEntity.badRequest().build();
        }

        try {
            Order savedOrder = orderService.createOrder(order);

            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(savedOrder);

        } catch (IllegalArgumentException e) {
        	System.out.println("ERROR AL CREAR PEDIDO: " + e.getMessage());

            return ResponseEntity.badRequest().build();
        }
    }

    // Consultar todos los pedidos
    @RequestMapping(method = RequestMethod.GET)
    @ResponseBody
    public List<Order> getAllOrders() {
        return orderService.getAllOrders();
    }
}