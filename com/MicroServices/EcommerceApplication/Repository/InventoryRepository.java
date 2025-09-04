package com.MicroServices.EcommerceApplication.Repository;

import com.MicroServices.EcommerceApplication.Model.InventoryModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InventoryRepository extends JpaRepository<InventoryModel,Long> {
}
