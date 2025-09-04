package com.MicroServices.EcommerceApplication.Controller;

import com.MicroServices.EcommerceApplication.Model.OrderModel;
import com.MicroServices.EcommerceApplication.Service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class OrderController {
    @Autowired
    private OrderService orderService;

    @GetMapping("/orders")
    public ResponseEntity<List<OrderModel>> getAllOrders() {
        return ResponseEntity.ok(orderService.getAllOrders());
    }

    @GetMapping("/order/{id}")
    public Optional<OrderModel> getOrderById(@PathVariable Long id) {
        return orderService.getOrderById(id);
    }

    @PostMapping("/addOrder")
    public OrderModel saveOrder(@RequestBody OrderModel order) {
        return orderService.saveOrder(order);
    }

    @PutMapping("/updateOrder/{id}")
    public ResponseEntity<OrderModel> updateOrder(@PathVariable long id, @RequestBody OrderModel updatedOrder) {
        OrderModel order = orderService.updateOrderById(id, updatedOrder);
        return ResponseEntity.ok(order);
    }

    @DeleteMapping("/order/{id}")
    public ResponseEntity<Void> deleteOrder(@PathVariable long id) {
        orderService.deleteOrderById(id);
        return ResponseEntity.noContent().build();
    }
}
