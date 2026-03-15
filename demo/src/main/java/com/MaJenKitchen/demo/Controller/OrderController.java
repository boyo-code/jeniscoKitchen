package com.MaJenKitchen.demo.Controller;

import com.MaJenKitchen.demo.Model.Orders;
import com.MaJenKitchen.demo.Service.OrderService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public Orders createOrder(@RequestBody Orders orders) {
        return orderService.createOrder(orders);
    }

    @DeleteMapping("/{id}")
    public void deleteorder(@PathVariable long id) {
        orderService.deletOrder(id);
    }

    @GetMapping("/{id}")
    public Orders getOrder(@PathVariable long id) {
        return orderService.getOrder(id);
    }

    @PatchMapping("/{id}")
    public Orders UpdateOder(@PathVariable long id, @RequestBody Orders updateOrder) {
        return orderService.updateOrder(id, updateOrder);
    }

    // only admin should call this (configured in security)
    @GetMapping
    public java.util.List<Orders> getAllOrders() {
        return orderService.findAll();
    }
}
