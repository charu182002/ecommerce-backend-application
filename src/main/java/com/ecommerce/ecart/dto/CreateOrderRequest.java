package com.ecommerce.ecart.dto;

import java.io.Serializable;
import java.util.List;

public class CreateOrderRequest implements Serializable{
      private List<OrderItemDto> orderItems;

	public List<OrderItemDto> getOrderItems() {
		return orderItems;
	}

	public void setOrderItems(List<OrderItemDto> orderItems) {
		this.orderItems = orderItems;
	}
      
      
}
