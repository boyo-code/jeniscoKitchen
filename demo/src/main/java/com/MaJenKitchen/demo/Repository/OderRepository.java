package com.MaJenKitchen.demo.Repository;
import com.MaJenKitchen.demo.Model.Orders;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OderRepository extends JpaRepository<Orders,Long> {

}
