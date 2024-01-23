package com.test.security.demo.model;

import jakarta.persistence.*;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "products")
public class Product {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long productId;
	
	@Column(name = "product_name", nullable = false)
	private String productName;
	
	@Column(name = "description", nullable = true)
	private String description;
	
	@Column(name = "item_amount", nullable = false)
	private int itemAmount;
	
	@Column(name = "unit_cost", nullable = false)
	private double unitCost;
	
	@Column(name = "total_amount", nullable = false)
	private double totalAmount;
	
	@OneToOne
	@JoinColumn(name = "id_invoice", referencedColumnName = "idInvoice")
	private Invoice invoice;
	
}