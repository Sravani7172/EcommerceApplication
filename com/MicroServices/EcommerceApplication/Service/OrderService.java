package com.MicroServices.EcommerceApplication.Service;

import com.MicroServices.EcommerceApplication.Model.OrderModel;
import com.MicroServices.EcommerceApplication.Repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    public List<OrderModel> getAllOrders(){
        return orderRepository.findAll();
    }

    public Optional<OrderModel> getOrderById(Long id){
        return orderRepository.findById(id);
    }

    public OrderModel saveOrder(OrderModel order){
        return orderRepository.save(order);
    }

    public OrderModel updateOrderById(long id,OrderModel updatedOrder){
        OrderModel order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order ID " + id + " not found"));
        //order.setOrderDate(updatedOrder.getOrderDate());
        order.setId(updatedOrder.getId());
        order.setProductId(updatedOrder.getProductId());
        order.setUserId(updatedOrder.getUserId());
        order.setTotalPrice(updatedOrder.getTotalPrice());
        order.setQuantity(updatedOrder.getQuantity());
        return orderRepository.save(order);
    }

    public void deleteOrderById(long id){
        orderRepository.deleteById(id);
    }

}
