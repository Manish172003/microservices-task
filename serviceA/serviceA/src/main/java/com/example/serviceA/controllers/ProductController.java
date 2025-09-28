package com.example.serviceA.controllers;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.serviceA.dtos.ProductResponse;
import com.example.serviceA.entities.Product;
import com.example.serviceA.services.ProductService;

@RestController
@RequestMapping("/products")
public class ProductController 
{
   private final ProductService productService;
   
   public ProductController(ProductService productService) {
	   this.productService = productService;
   }
   
   @GetMapping("/{productId}")
   public ProductResponse getProductReviews(@PathVariable("productId") long id) 
   {
	   return productService.getProductReviews(id);
   }
   
   @GetMapping
   public List<ProductResponse> getAllProducts() 
   {
	   return productService.getAllProducts();
   }
   
   @PostMapping
   public ProductResponse addProduct(@RequestBody Product product) {
	   return productService.addProduct(product);
   }
   
   
}
