package com.shidiq.order.service;

import com.shidiq.order.model.Order;
import com.shidiq.order.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OrderService {
    
    @Autowired
    private OrderRepository orderRepository;

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Order getOrderById(Long id) {
        Optional<Order> order = orderRepository.findById(id);
        return order.orElse(null);
    }

    public Order createOrder(Order order) {
        return orderRepository.save(order);
    }

    // public Order updateOrder(Long id, Order orderDetails) {
    //     Order order = orderRepository.findById(id).orElse(null);
    //     if (order != null) {
    //         order.setProduk(orderDetails.getProduk());
    //         order.setPelanggan(orderDetails.getPelanggan());
    //         order.setJumlah(orderDetails.getJumlah());
    //         order.setTotal(orderDetails.getTotal());
    //         return orderRepository.save(order);
    //     }
    //     return null;
    // }

    public void deleteOrder(Long id) {
        orderRepository.deleteById(id);
    }

}
