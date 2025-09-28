package com.example.serviceA.dtos;
import java.util.List;
import com.example.serviceA.entities.Review;

public class ProductResponse {
    private Long id;
    private String name;
    private String description;
    private Double price;
    private List<Review> reviews;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }

    public List<Review> getReviews() { return reviews; }
    public void setReviews(List<Review> reviews) { this.reviews = reviews; }
}
