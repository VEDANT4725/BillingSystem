package com.indore.controller;

import com.indore.entity.MenuItem;
import com.indore.repository.MenuItemRepository;
import com.indore.service.MenuItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.awt.*;
import java.util.List;

@RestController
@RequestMapping("/api/menu")
@RequiredArgsConstructor
public class MenuController {

    private final MenuItemService menuItemService;

    //Add menu item
    @PostMapping
    public MenuItem addItem(@RequestBody MenuItem menu){
        return menuItemService.addItem(menu);
    }

    //Get the menu data
    public List<MenuItem> getAll(){
        return menuItemService.getAll();
    }

    @PutMapping("/{id}")
    public MenuItem update(@PathVariable Long id, @RequestBody MenuItem menuItem){
        return  menuItemService.update(id, menuItem);
    }

    @DeleteMapping("{id}") //direct value direct pathvariable
    public void delete(@PathVariable Long id){
        menuItemService.delete(id);
    }


}
