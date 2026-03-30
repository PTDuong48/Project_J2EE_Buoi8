package com.example.demo_buoi6.service;

import com.example.demo_buoi6.model.CartItem;
import com.example.demo_buoi6.model.Order;
import com.example.demo_buoi6.model.OrderDetail;
import com.example.demo_buoi6.repository.OrderDetailRepository;
import com.example.demo_buoi6.repository.OrderRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private OrderDetailRepository orderDetailRepository;

    @Autowired
    private CartService cartService;

    @Transactional
    public Order createOrder(String customerName, String phone, String address) {
        List<CartItem> cartItems = cartService.getCartItems();
        if (cartItems.isEmpty()) {
            throw new RuntimeException("Giỏ hàng trống");
        }

        // Tạo Order
        Order order = new Order();
        order.setCustomerName(customerName);
        order.setPhone(phone);
        order.setAddress(address);
        order.setTotalAmount(cartService.getTotalPrice());
        order.setOrderDate(LocalDateTime.now());
        
        Order savedOrder = orderRepository.save(order);

        // Tạo OrderDetail
        for (CartItem item : cartItems) {
            OrderDetail detail = new OrderDetail();
            detail.setOrder(savedOrder);
            detail.setProduct(item.getProduct());
            detail.setQuantity(item.getQuantity());
            detail.setUnitPrice(item.getProduct().getPrice());
            orderDetailRepository.save(detail);
        }

        // Xóa giỏ hàng
        cartService.clearCart();

        return savedOrder;
    }
}
