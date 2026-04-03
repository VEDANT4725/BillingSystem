package com.indore.controller;

import com.indore.dto.BillResponse;
import com.indore.dto.CreateOrderRequest;
import com.indore.entity.Order;
import com.indore.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/order")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;
//    order creation
    @PostMapping
    public Order create(@RequestBody CreateOrderRequest request){
        return orderService.createOrder(request);//name,email,phone
    }

    //fetch All order
    @GetMapping
    public List<Order> getAllOrder(){
        return orderService.getAllOrders();
    }

    //addItem
    @PostMapping("/{orderId}/add")
    public Order addItem(@PathVariable Long orderId,@RequestParam Long itemId, @RequestParam int qty){
        return orderService.addItem(orderId,itemId,qty);
    }

    //checkOut
    @PostMapping("/{orderId}/checkout")
    public Order checkOut(@PathVariable Long orderId){
        return orderService.checkout(orderId);
    }

    //update quantity of the item for the particular order
    @PutMapping("/{orderId}/update-item")
    public Order updateQty(@PathVariable Long orderId, @RequestParam Long itemId, @RequestParam int qty){
        return orderService.updateQuantity(orderId,itemId,qty);
    }

//    get order based on the id
    @GetMapping("/{id}")
    public Order getOrder(@PathVariable Long id){
        return orderService.getOrder(id);
    }

    //calculate bill
    @GetMapping("/{id}/bill")
    public BillResponse getBill(@PathVariable Long id){
        return orderService.calculateBill(id);
    }

    //send bill
    @PostMapping("/{id}/sendBill")
    public ResponseEntity<String> sendBillByEmail(@PathVariable Long id, @RequestParam String email){
        try {
            byte[] pdf = orderService.generateBillPdf(id);
            orderService.sendBill(email, pdf);
            return ResponseEntity.ok("bill send successfully" + email);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("failed to send Bill" + e.getMessage());
        }
    }

}
