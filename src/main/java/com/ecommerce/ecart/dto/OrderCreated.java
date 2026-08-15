package com.ecommerce.ecart.dto;

import java.io.Serializable;

public class OrderCreated implements Serializable{

	private String orderNo;

	public String getOrderNo() {
		return orderNo;
	}

	public void setOrderNo(String orderNo) {
		this.orderNo = orderNo;
	}

	public OrderCreated(String orderNo) {
		super();
		this.orderNo = orderNo;
	}
	
	
}
