package com.ecommerce.ecart.dto;

import java.io.Serializable;

public class ProductImageDto implements Serializable{
       private String url;

	public String getUrl() {
		return url;
	}

	public void setUrl(String url) {
		this.url = url;
	}

	public ProductImageDto(String url) {
		super();
		this.url = url;
	}
       
       
//	public ProductImageDto()
//	{
//		
//	}
}
