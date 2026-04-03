package com.indore.service;

import com.indore.entity.MenuItem;
import com.indore.repository.MenuItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MenuItemService {

    private final MenuItemRepository menuItemRepository;

    //add items in menu
    public MenuItem addItem(MenuItem menu){
        menu.setCreateAtTime(LocalDateTime.now());
        return menuItemRepository.save(menu);
    }

    //get all the menuu data

    public List<MenuItem> getAll(){
        return menuItemRepository.findAll();
    }

    //update
    public MenuItem update(Long id,MenuItem menuItem){
        com.indore.entity.MenuItem menuItem1 = menuItemRepository.findById(id).orElseThrow();
        menuItem1.setName(menuItem.getName());
        menuItem1.setCategory(menuItem.getCategory());
        menuItem1.setPrice(menuItem.getPrice());
        menuItem1.setAvailable(menuItem.isAvailable());

        return menuItemRepository.save(menuItem1);
    }

    public void delete(long id){
        MenuItem item = menuItemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("id not found "));

        menuItemRepository.deleteById(item.getId());
    }
}
