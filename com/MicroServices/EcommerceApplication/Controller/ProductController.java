package com.MicroServices.EcommerceApplication.Controller;

import com.MicroServices.EcommerceApplication.Model.ProductModel;
import com.MicroServices.EcommerceApplication.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
//@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping("/products")
    public ResponseEntity<List<ProductModel>> getAllProducts(){
        return ResponseEntity.ok(productService.getAllProducts());
    }

    @GetMapping("/productId{id}")
    public Optional<ProductModel> getProductById(@PathVariable Long id){
        return productService.getProductById(id);
    }

    @PostMapping ("/addProduct")
    public ProductModel saveProduct(@RequestBody ProductModel product){
        return productService.saveProduct(product);
    }

    @PutMapping("/update{id}")
    public ResponseEntity<ProductModel> updateProduct(@PathVariable long id,@RequestBody ProductModel updatedProduct){
        ProductModel product = productService.updateProduct(id, updatedProduct);
        return ResponseEntity.ok(product);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable long id){
        productService.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }


}
