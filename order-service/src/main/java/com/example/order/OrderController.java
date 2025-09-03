package com.example.order;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {
    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @PostMapping("/{id}")
    public String create(@PathVariable("id") String id) {
        service.startOrder(id);
        return "Order started: " + id;
    }
}
