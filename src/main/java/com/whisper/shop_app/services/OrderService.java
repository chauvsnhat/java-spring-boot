package com.whisper.shop_app.services;

import com.whisper.shop_app.dtos.OrderDTO;
import com.whisper.shop_app.models.*;
import com.whisper.shop_app.repositories.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.Date;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final UserRepository userRepository;
    private final OrderRepository orderRepository;

    public Order createOrder(OrderDTO orderDTO) throws Exception {
        // Tìm xem user có tồn tại ko
        User user = userRepository.findById(orderDTO.getUserId())
                .orElseThrow(() -> new Exception("Cannot find user with id: "+orderDTO.getUserId()));

        // Convert orderDTO -> Order
        // Dùng thư viện ModelMapper sẽ ngắn hơn, nhưng dùng Builder cho dễ hiểu
        Order order = new Order();
        order.setUser(user);
        order.setFullName(orderDTO.getFullName());
        order.setEmail(orderDTO.getEmail());
        order.setPhoneNumber(orderDTO.getPhoneNumber());
        order.setAddress(orderDTO.getAddress());
        order.setNote(orderDTO.getNote());
        order.setTotalMoney(orderDTO.getTotalMoney());
        order.setOrderDate(new Date());
        order.setStatus("pending");
        order.setShippingAddress(orderDTO.getShippingAddress());
        order.setShippingMethod(orderDTO.getShippingMethod());
        order.setPaymentMethod(orderDTO.getPaymentMethod());
        order.setActive(true);

        return orderRepository.save(order);
    }

    public Order getOrder(Long id) {
        return orderRepository.findById(id).orElse(null);
    }

    public List<Order> findByUserId(Long userId) {
        return orderRepository.findByUserId(userId);
    }

    public void deleteOrder(Long id) {
        Order order = orderRepository.findById(id).orElse(null);
        // Không xóa cứng, chỉ xóa mềm (active = false)
        if(order != null) {
            order.setActive(false);
            orderRepository.save(order);
        }
    }
}