package com.MaJenKitchen.demo.Service;

import com.MaJenKitchen.demo.Model.MenuItems;
import com.MaJenKitchen.demo.Repository.MenuItemsRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MenuItemsService {

    private final MenuItemsRepo menuItemsRepo;

    public MenuItemsService(MenuItemsRepo menuItemsRepo) {
        this.menuItemsRepo = menuItemsRepo;
    }

    public List<MenuItems> findAll() {
        return menuItemsRepo.findAll();
    }

    public MenuItems findById(Long id) {
        return menuItemsRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("menu item not found"));
    }

    public MenuItems create(MenuItems item) {
        return menuItemsRepo.save(item);
    }

    public MenuItems update(Long id, MenuItems update) {
        MenuItems existing = findById(id);
        if (update.getName() != null) {
            existing.setName(update.getName());
        }
        if (update.getDescription() != null) {
            existing.setDescription(update.getDescription());
        }
        if (update.getPrice() != null) {
            existing.setPrice(update.getPrice());
        }
        existing.setAvailableToday(update.isAvailableToday());
        return menuItemsRepo.save(existing);
    }

    public void delete(Long id) {
        menuItemsRepo.deleteById(id);
    }
}
