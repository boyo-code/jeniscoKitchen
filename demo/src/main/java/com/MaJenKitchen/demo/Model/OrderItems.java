package com.MaJenKitchen.demo.Model;

import jakarta.persistence.*;
import org.springframework.core.annotation.Order;

@Entity
public class OrderItems {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;
    @Column  (name = "order_id", nullable = false)
    private Long orderID;
    @Column  (name = "menu_item_id", nullable = false)
    private Long menuItemID;
    @Column  (name = "quantity", nullable = false)
    private int quantity;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public Long getMenuItemID() {
        return menuItemID;
    }

    public void setMenuItemID(Long menuItemID) {
        this.menuItemID = menuItemID;
    }

    public Long getOrderID() {
        return orderID;
    }

    public void setOrderID(Long orderID) {
        this.orderID = orderID;
    }
}

