package com.MicroServices.EcommerceApplication.Service;

import com.MicroServices.EcommerceApplication.Model.ProductModel;
import com.MicroServices.EcommerceApplication.Repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;

    //Get all products
    public List<ProductModel> getAllProducts(){
        return productRepository.findAll();
    }

    //Get Product by id
    public Optional<ProductModel> getProductById(Long id){
        return productRepository.findById(id);
    }

    //Add a new product
    public ProductModel saveProduct(ProductModel product){
        return productRepository.save(product);
    }

    //update a product by id
    public ProductModel updateProduct(long id, ProductModel updatedProduct){
        ProductModel product = productRepository.findById(id).orElseThrow(()->new RuntimeException("Product ID "+ id + "not found"));
        product.setProductName(updatedProduct.getProductName());
        product.setProductDescription(updatedProduct.getProductDescription());
        product.setPrice(updatedProduct.getPrice());
        product.setStockQuantity(updatedProduct.getStockQuantity());
        return productRepository.save(product);
    }

    public void deleteProduct(long id) {
        productRepository.deleteById(id);
    }
}
