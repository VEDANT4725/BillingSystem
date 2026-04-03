package com.indore.service;

import com.indore.dto.BillResponse;
import com.indore.dto.CreateOrderRequest;
import com.indore.entity.MenuItem;
import com.indore.entity.Order;
import com.indore.entity.OrderItem;
import com.indore.exception.*;
import com.indore.repository.MenuItemRepository;
import com.indore.repository.OrderItemRepository;
import com.indore.repository.OrderRepository;
import com.indore.repository.UserRepository;
import com.indore.util.PdfGenerator;
//import com.indore.util.pdfgenerator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.validation.beanvalidation.CustomValidatorBean;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final MenuItemRepository menuItemRepository;
    private final UserRepository userRepository;
    private final EmailService emailService;

    public Order createOrder(CreateOrderRequest request){
        Order order = new Order();
        order.setCustomerName(request.getCustomerName());
        order.setCustomerEmail(request.getCustomerEmail());
        order.setCustomerPhone(request.getCustomerPhone());

        return orderRepository. save(order);
    }

    //getAllOrder
    public List<Order> getAllOrders(){
        return orderRepository.findAll();
    }

    //addItem
    public Order addItem(Long orderId,Long menuItemId,int qty){
        if(qty<=0){
            throw new ValidationException(CustomValidationMessage.INVALID_QUANTITY);
        }
        Order order = orderRepository.findById(orderId)
                .orElseThrow(()->new ResourceNotFoundException("order","id",orderId));

        MenuItem menuItem = menuItemRepository.findById(menuItemId)
                .orElseThrow(() -> new ResourceNotFoundException("order", "id", menuItemId));

        if(!menuItem.isAvailable()){
            throw new BuisnessException(CustomValidationMessage.MENU_ITEM_NOT_AVAILABLE);
        }


        OrderItem item = OrderItem.builder()
                .order(order)
                .menuItem(menuItem)
                .quantity(qty)
                .price(menuItem.getPrice() * qty)
                .build();
        orderItemRepository.save(item);

        order.setTotalAmount(order.getTotalAmount() + item.getPrice());

        return orderRepository.save(order);
    }

    //update the quantity

    public Order updateQuantity(Long orderId,Long itemId,int qty){
        OrderItem item = orderItemRepository.findById(itemId)
                .orElseThrow();

        Order order = item.getOrder();

        //substract
        order.setTotalAmount(order.getTotalAmount()-item.getPrice());

        //update the values
        item.setQuantity(qty);
        item.setPrice(item.getMenuItem().getPrice()*qty);

        orderItemRepository.save(item);

        //add new prize
        order.setTotalAmount(order.getTotalAmount()+item.getPrice());

        return orderRepository.save(order);
    }

    //get the id
    public Order getOrder(Long id){
        return orderRepository.findById(id)
                .orElseThrow(()->new RuntimeException("order not found"));
    }

    //calculate the bill
    public BillResponse calculateBill(Long orderId){
        Order order = orderRepository.findById(orderId).orElseThrow();
        double subTotal = order.getTotalAmount();
        double tax = subTotal*0.05;

//        discount
        double discount = subTotal>500?0.10:0;
        double grandTotal = subTotal +tax - discount;

        return BillResponse.builder()
                .subTotal(subTotal)
                .tax(tax)
                .discount(discount)
                .grandTotal(grandTotal)
                .build();

    }

    public Order checkout(Long orderId){
        Order order = orderRepository.findById(orderId).orElseThrow(() -> new RuntimeException("Order not found"));
        order.setStatus("completed");
        return orderRepository.save(order);
    }


    //generate the bill pdf

    public byte[] generateBillPdf(Long orderId){
        Order order = orderRepository.findById(orderId).orElseThrow(() -> new RuntimeException("Order not found"));
        return PdfGenerator.generate(order);
    }

    public void sendEmail(String email, byte[] pdf){
        try {
            emailService.sendBill(email,pdf);
        } catch (Exception e) {
            throw new EmailServiceException(CustomValidationMessage.EMAIL_SENDING_FAILED, e);
        }
    }


}
