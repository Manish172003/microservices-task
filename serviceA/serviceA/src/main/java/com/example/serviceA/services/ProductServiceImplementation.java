package com.example.serviceA.services;
import com.example.serviceA.dtos.ProductResponse;
import com.example.serviceA.entities.Product;
import com.example.serviceA.entities.Review;
import com.example.serviceA.repositories.ProductRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductServiceImplementation implements ProductService{

    private final ProductRepository productRepository;
    private final WebClient webClient;

    public ProductServiceImplementation(ProductRepository productRepository,WebClient webClient) {
        this.productRepository = productRepository;
        this.webClient = webClient;
    }
    
    
	public ProductResponse getProductReviews(long id) {
		try {
			Product pr = productRepository.findById(id).get();
			List<Review> reviews = webClient.get().uri("/reviews/{productId}",pr.getId()).retrieve().bodyToFlux(Review.class)
					.collectList().block();
			
			  ProductResponse response = new ProductResponse();
	            response.setId(pr.getId());
	            response.setName(pr.getName());
	            response.setDescription(pr.getDescription());
	            response.setPrice(pr.getPrice());
	            response.setReviews(reviews);
		
			return response;
		}catch(Exception e) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND);
		}
	}

    public List<ProductResponse> getAllProducts() {
        
        return productRepository.findAll().stream().map(product -> {
            List<Review> reviews = webClient.get()
                    .uri("/reviews/{productId}", product.getId())
                    .retrieve()
                    .bodyToFlux(Review.class)
                    .collectList()
                    .block();

            ProductResponse response = new ProductResponse();
            response.setId(product.getId());
            response.setName(product.getName());
            response.setDescription(product.getDescription());
            response.setPrice(product.getPrice());
            response.setReviews(reviews);

            return response;
        }).collect(Collectors.toList());
    }
    
	public ProductResponse addProduct(Product product) {
		
        Product savedProduct = productRepository.save(product);
        
        ProductResponse response = new ProductResponse();
        response.setId(savedProduct.getId());
        response.setName(savedProduct.getName());
        response.setDescription(savedProduct.getDescription());
        response.setPrice(savedProduct.getPrice());
        
        return response;
	}

	
}

