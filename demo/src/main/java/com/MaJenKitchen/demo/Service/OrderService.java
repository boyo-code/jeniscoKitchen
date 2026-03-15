package com.MaJenKitchen.demo.Service;

import com.MaJenKitchen.demo.Model.Orders;
import com.MaJenKitchen.demo.Repository.OderRepository;
import org.springframework.stereotype.Service;

import java.io.IOException;

@Service
public class OrderService {

    private final OderRepository oderRepository;

    public OrderService(OderRepository oderRepository) {
        this.oderRepository = oderRepository;
    }

    public Orders createOrder(Orders orders) {
        return oderRepository.save(orders);
    }

    public void deletOrder(long id) {
        if (oderRepository.existsById(id)) {
            oderRepository.deleteById(id);
        } else {
            throw new RuntimeException("id does not exist");
        }
    }

    public Orders getOrder(Long id) {
        return oderRepository.findById(id).
                orElseThrow(() -> new RuntimeException("id does not exist"));
    }

    public Orders updateOrder(long id, Orders orders) {
        Orders currentOrder = oderRepository.findById(id).
                orElseThrow(() -> new RuntimeException("order not found"));
        if (orders.getAddress() != null) {
            currentOrder.setAddress(orders.getAddress());
        }
        if (orders.getCustomerName() != null) {
            currentOrder.setCustomerName(orders.getCustomerName());
        }
        return oderRepository.save(currentOrder);
    }

    public java.util.List<Orders> findAll() {
        return oderRepository.findAll();
    }
}
