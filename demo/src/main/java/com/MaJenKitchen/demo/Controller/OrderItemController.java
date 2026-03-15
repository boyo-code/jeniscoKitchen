package com.MaJenKitchen.demo.Controller;

import com.MaJenKitchen.demo.Model.OrderItems;
import com.MaJenKitchen.demo.Model.Users;
import com.MaJenKitchen.demo.Service.OrderItemService;
import org.springframework.web.bind.annotation.*;

// switched to RestController so that responses are serialized as JSON
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/order-items")
public class OrderItemController {

    private final OrderItemService orderItemService;

    public OrderItemController(OrderItemService orderItemService) {
        this.orderItemService = orderItemService;
    }

    @PostMapping
    public OrderItems createOderItem(@RequestBody OrderItems orderItems) {
        return orderItemService.createOrderItem(orderItems);
    }

    @DeleteMapping("/{id}")
    public void deleteOrderItem(@PathVariable Long id) {
        orderItemService.deleteOrderItem(id);
    }

    @PatchMapping("/{id}")
    public OrderItems UpdateOrderItem(@PathVariable long id, @RequestBody OrderItems orderItems) {
        return orderItemService.updateOrder(id, orderItems);
    }

    @GetMapping
    public List<OrderItems> getAllItems() {
        return orderItemService.GetAllOrders();
    }
}
