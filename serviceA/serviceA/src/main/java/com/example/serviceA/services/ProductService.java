package com.example.serviceA.services;
import java.util.List;
import com.example.serviceA.dtos.ProductResponse;
import com.example.serviceA.entities.Product;


public interface ProductService {
	public List<ProductResponse> getAllProducts();
	public ProductResponse getProductReviews(long id);
	public ProductResponse addProduct(Product product);
}
