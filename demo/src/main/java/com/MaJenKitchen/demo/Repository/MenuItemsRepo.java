package com.MaJenKitchen.demo.Repository;

import com.MaJenKitchen.demo.Model.MenuItems;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MenuItemsRepo extends JpaRepository<MenuItems, Long> {
}
