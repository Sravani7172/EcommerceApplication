package com.MicroServices.EcommerceApplication.Repository;

import com.MicroServices.EcommerceApplication.Model.ProductModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<ProductModel,Long> {
}
