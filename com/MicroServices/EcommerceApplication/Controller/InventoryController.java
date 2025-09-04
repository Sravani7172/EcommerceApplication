package com.MicroServices.EcommerceApplication.Controller;

import com.MicroServices.EcommerceApplication.Model.InventoryModel;
import com.MicroServices.EcommerceApplication.Service.InventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class InventoryController {
    @Autowired
    private InventoryService inventoryService;

    @GetMapping("/inventories")
    public ResponseEntity<List<InventoryModel>> getAllInventories() {
        return ResponseEntity.ok(inventoryService.getAllInventories());
    }

    @GetMapping("/inventory/{id}")
    public Optional<InventoryModel> getInventoryById(@PathVariable Long id) {
        return inventoryService.getInventoryById(id);
    }

    @PostMapping("/addInventory")
    public InventoryModel saveInventory(@RequestBody InventoryModel inventory) {
        return inventoryService.saveInventory(inventory);
    }

    @PutMapping("/updateInventory/{id}")
    public ResponseEntity<InventoryModel> updateInventory(@PathVariable long id, @RequestBody InventoryModel updatedInventory) {
        InventoryModel inventory = inventoryService.updateInventory(id, updatedInventory);
        return ResponseEntity.ok(inventory);
    }

    @DeleteMapping("/inventory/{id}")
    public ResponseEntity<Void> deleteInventory(@PathVariable long id) {
        inventoryService.deleteInventory(id);
        return ResponseEntity.noContent().build();
    }
}
