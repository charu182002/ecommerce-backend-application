package com.ecommerce.ecart.dto;

import java.io.Serializable;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ProductReviewDto implements Serializable{
	
	   @NotNull(message = "Product ID is required")
       private Long productId;
	   
	   @NotBlank(message = "Comment is required")
       private String comment;
	   
	   @NotNull(message = "Rating is required")
       private Double rating;
       
       public ProductReviewDto()
       {
    	   
       }
       
	public Long getProductId() {
		return productId;
	}
	public void setProductId(Long productId) {
		this.productId = productId;
	}
	public String getComment() {
		return comment;
	}
	public void setComment(String comment) {
		this.comment = comment;
	}
	public Double getRating() {
		return rating;
	}
	public void setRating(Double rating) {
		this.rating = rating;
	}
       
       
}
