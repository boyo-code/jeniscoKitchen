package com.MaJenKitchen.demo.Service;

import com.MaJenKitchen.demo.Model.OrderItems;
import com.MaJenKitchen.demo.Repository.OrderItemRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderItemService {
    @Autowired
    private OrderItemRepo orderItemRepo;

    public OrderItems createOrderItem(OrderItems orderItems){
        return orderItemRepo.save(orderItems);
    }
    public List<OrderItems> GetAllOrders(){
        return orderItemRepo.findAll();
    }
    public OrderItems updateOrder(long id, OrderItems orderItems){
        OrderItems currentOI = orderItemRepo.findById(id).
                orElseThrow(()->new RuntimeException("order not found"));
        if(orderItems.getMenuItemID()!=null)
            currentOI.setMenuItemID(orderItems.getMenuItemID());
        if(orderItems.getQuantity()!= currentOI.getOrderID())
            currentOI.setQuantity(orderItems.getQuantity());
        return orderItemRepo.save(orderItems);
        }
    public void deleteOrderItem(long id ){
        orderItemRepo.deleteById(id);
    }
    }

