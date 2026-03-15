package com.MaJenKitchen.demo.Controller;

import com.MaJenKitchen.demo.Model.MenuItems;
import com.MaJenKitchen.demo.Service.MenuItemsService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/menu-items")
public class MenuItemsController {

    private final MenuItemsService menuItemsService;

    public MenuItemsController(MenuItemsService menuItemsService) {
        this.menuItemsService = menuItemsService;
    }

    @GetMapping
    public List<MenuItems> getAll() {
        return menuItemsService.findAll();
    }

    @GetMapping("/{id}")
    public MenuItems getById(@PathVariable Long id) {
        return menuItemsService.findById(id);
    }

    @PostMapping
    public MenuItems create(@RequestBody MenuItems menuItem) {
        return menuItemsService.create(menuItem);
    }

    @PatchMapping("/{id}")
    public MenuItems update(@PathVariable Long id, @RequestBody MenuItems menuItem) {
        return menuItemsService.update(id, menuItem);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        menuItemsService.delete(id);
    }
}
