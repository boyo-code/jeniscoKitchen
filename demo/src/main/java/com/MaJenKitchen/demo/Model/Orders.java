package com.MaJenKitchen.demo.Model;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
public class Orders {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "customer_name", nullable = false)
    private String customerName;
    @Column(name = "phone", nullable = false)
    private String phone;
    @Column(name = "address", nullable = false)
    private String address;

    public String getAddress() {
        return this.address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
    @Column(name = "payment_method")
    private String paymentMethod;
    @Column(name = "delivery_requested_time")
    private LocalTime deliveryRequestedTime;
    @Column(name = "estimated_delivery_time")
    private LocalTime estimatedDeliveryTime;
    @Column(name = "status")
    private String status = "PENDING";

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public LocalTime getDeliveryRequestedTime() {
        return deliveryRequestedTime;
    }

    public void setDeliveryRequestedTime(LocalTime deliveryRequestedTime) {
        this.deliveryRequestedTime = deliveryRequestedTime;
    }

    public LocalTime getEstimatedDeliveryTime() {
        return estimatedDeliveryTime;
    }

    public void setEstimatedDeliveryTime(LocalTime estimatedDeliveryTime) {
        this.estimatedDeliveryTime = estimatedDeliveryTime;
    }

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();
}
