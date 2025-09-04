package com.MicroServices.EcommerceApplication.Service;

import com.MicroServices.EcommerceApplication.Model.InventoryModel;
import com.MicroServices.EcommerceApplication.Repository.InventoryRepository;
import com.MicroServices.EcommerceApplication.Repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class InventoryService {

    @Autowired
    private InventoryRepository inventoryRepository;

    public List<InventoryModel> getAllInventories(){
        return inventoryRepository.findAll();
    }

    public Optional<InventoryModel> getInventoryById(Long id){
        return inventoryRepository.findById(id);
    }

    public InventoryModel saveInventory(InventoryModel inventory){
        return inventoryRepository.save(inventory);
    }

    public InventoryModel updateInventory(long id,InventoryModel updatedInventory){
        InventoryModel inventory = inventoryRepository.findById(id)
                .orElseThrow(()->new RuntimeException("Inventory ID "+ id + " not found"));
        inventory.setProductId(updatedInventory.getProductId());
        inventory.setQuantityAvailable(updatedInventory.getQuantityAvailable());
        return inventoryRepository.save(inventory);
    }

    public void deleteInventory(long id){
        inventoryRepository.deleteById(id);
    }
}
