package com.indore.config;

import com.indore.entity.MenuItem;
import com.indore.entity.Order;
import com.indore.entity.OrderItem;
import com.indore.entity.User;
import com.indore.repository.MenuItemRepository;
import com.indore.repository.OrderItemRepository;
import com.indore.repository.OrderRepository;
import com.indore.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer {

    private final OrderItemRepository orderItemRepository;
    private final MenuItemRepository menuItemRepository;
    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    @Bean
    public CommandLineRunner initData(){
        return args -> {
            log.info("initialozing database data");

            if(userRepository.count() == 0){
                initializeAdminUser();
                log.info("admin user initialized Successfully");
            }

            //initialize menuitem if table is empty
            if(menuItemRepository.count()==0){
                initializeMenuItem();
                log.info("menu item intialized successfully");
            }

            //initialize sample order if table is empty
            if(orderRepository.count()==0){
                initializeorders();
                log.info("menu item initialized succesfully");
            }
        };
    }

    private void initializeorders() {
        List<MenuItem> menuItems=menuItemRepository.findAll();
        if(menuItems.size()>=5) return;
        //simple order

        Order order1 = Order.builder()
                .customerName("vedant")
                .customerEmail("ved@gmal.com")
                .customerPhone("6268642621")
                .status("completed")
                .totalAmount(1000)
                .paymentMethod("cash")
                .paymentStatus("paid")
                .createdAt(LocalDateTime.now())
                .build();

        Order order2 = Order.builder()
                .customerName("nandini")
                .customerEmail("nandini@gmal.com")
                .customerPhone("6268242621")
                .status("completed")
                .totalAmount(1200)
                .paymentMethod("online")
                .paymentStatus("paid")
                .createdAt(LocalDateTime.now())
                .build();

        order1=orderRepository.save(order1);
        order2=orderRepository.save(order2);

        OrderItem item1 = OrderItem.builder()
                .order(order1)
                .menuItem(menuItems.get(0))
                .quantity(2)
                .price(200)
                .build();
        OrderItem item2 = OrderItem.builder()
                .order(order2)
                .menuItem(menuItems.get(3))
                .quantity(3)
                .price(500)
                .build();

//        orderRepository.saveAll(List.of(item1,item2));
        orderItemRepository.saveAll(List.of(item1,item2));
    }

    private void initializeMenuItem() {

        List<MenuItem> menuItems = List.of(
                MenuItem.builder()
                        .name("burger")
                        .Category("Fast Food")
                        .price(150.00)
                        .available(true)
                        .createAtTime(LocalDateTime.now())
                        .build(),

                MenuItem.builder()
                        .name("Pizza")
                        .Category("Fast Food")
                        .price(250.00)
                        .available(true)
                        .createAtTime(LocalDateTime.now())
                        .build(),
                MenuItem.builder()
                        .name("Idli")
                        .Category("South india Food")
                        .price(15.00)
                        .available(true)
                        .createAtTime(LocalDateTime.now())
                        .build(),
                MenuItem.builder()
                        .name("Tea")
                        .Category("Beverages")
                        .price(50.00)
                        .available(true)
                        .createAtTime(LocalDateTime.now())
                        .build(),
                MenuItem.builder()
                        .name("mtt khaw")
                        .Category("Beverages")
                        .price(50.00)
                        .available(true)
                        .createAtTime(LocalDateTime.now())
                        .build()

        );

        menuItemRepository.saveAll(menuItems);
        log.info("save menuitems",menuItems.size());



    }

    private void initializeAdminUser() {
        User admin = User.builder()
                .userName("admin")
                .email("admin@restaurant.com")
                .fullname("Restaurant admin")
                .password(passwordEncoder.encode("admin123"))
                .role("ADMIN")
                .active(true)
                .createdAt(LocalDateTime.now())
                .build();


    }


}
