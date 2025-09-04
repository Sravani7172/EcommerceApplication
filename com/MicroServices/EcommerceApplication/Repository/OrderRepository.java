package com.MicroServices.EcommerceApplication.Repository;

import com.MicroServices.EcommerceApplication.Model.OrderModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository extends JpaRepository<OrderModel,Long> {
}
