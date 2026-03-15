package com.MaJenKitchen.demo.Repository;

import com.MaJenKitchen.demo.Model.OrderItems;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepo extends JpaRepository<OrderItems,Long> {
}
