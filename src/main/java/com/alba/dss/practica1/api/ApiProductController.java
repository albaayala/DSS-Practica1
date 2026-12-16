package com.alba.dss.practica1.api;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.alba.dss.practica1.model.Product;
import com.alba.dss.practica1.service.ProductService;

@RestController
@RequestMapping("/api/products")
public class ApiProductController {

    private final ProductService productService;

    public ApiProductController(ProductService productService) {
        this.productService = productService;
    }

    // Obtener todos los productos
    @GetMapping
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    // Obtener un producto por su ID
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {

        Product product = productService.getProductById(id);

        if (product == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(product);
    }
    
    // Añadir un porducto
    @PostMapping
    public ResponseEntity <Product> addProduct(@RequestBody Product product){
    	if(product.getName() == null || product.getName().trim().isEmpty() || product.getPrice() < 0) {
    		
    		return ResponseEntity.badRequest().build();
    	}
    	
    	product.setId(null);
    	productService.saveProduct(product);
    	
    	return ResponseEntity.status(HttpStatus.CREATED).body(product);
    }
    
    // Eliminar un producto
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id){
    	Product product = productService.getProductById(id);
    	
    	if (product == null) {
    		return ResponseEntity.notFound().build();
    	}
    	
    	productService.deleteProduct(product);
    	
    	return ResponseEntity.noContent().build();
    }
}