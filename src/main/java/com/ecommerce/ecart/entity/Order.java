package com.ecommerce.ecart.entity;

import java.util.ArrayList;
import jakarta.persistence.Column;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "orders")
public class Order {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
	
	@Column(unique = true, nullable = false)
	private String idempotencyKey;
	
	 @OneToMany(
		        mappedBy = "order",
		        cascade = CascadeType.ALL,
		        orphanRemoval = true
		    )
	private List<OrderItem> orderItems = new ArrayList<OrderItem>();
	
	private Double totalItemAmount;
	private Double taxAmount;
	private Double totalAmount;
	private String status;
	private String orderNo;
	
	
	public List<OrderItem> getOrderItems() {
		return orderItems;
	}
	public void setOrderItems(List<OrderItem> orderItems) {
		this.orderItems = orderItems;
	}
	public Double getTotalItemAmount() {
		return totalItemAmount;
	}
	public void setTotalItemAmount(Double totalItemAmount) {
		this.totalItemAmount = totalItemAmount;
	}
	public Double getTaxAmount() {
		return taxAmount;
	}
	public void setTaxAmount(Double taxAmount) {
		this.taxAmount = taxAmount;
	}
	public Double getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(Double totalAmount) {
		this.totalAmount = totalAmount;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getOrderNo() {
		return orderNo;
	}
	public void setOrderNo(String orderNo) {
		this.orderNo = orderNo;
	}
	
	public String getIdempotencyKey() {
	    return idempotencyKey;
	}

	public void setIdempotencyKey(String idempotencyKey) {
	    this.idempotencyKey = idempotencyKey;
	}
	
	
}
