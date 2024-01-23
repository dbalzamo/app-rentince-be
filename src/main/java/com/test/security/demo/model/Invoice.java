package com.test.security.demo.model;



import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "invoices")
@Getter
@Setter
public class Invoice
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long idInvoice;
	
	@Column(name = "date_of_issue")
	@Temporal(TemporalType.DATE)
	private Date dateOfIssue;
	
	@Column(name = "vat_number")
	@Size(max = 11)
	private Integer vatNumber;
	
	@Column(name = "taxable")
	private Double taxable;
	
	@Column(name = "vat_tax")
	private Double vatTax;
	
	@Column(name = "total_invoice")
	private Double totalInvoice;
	
	@Column(name = "method_of_payament")
	private String methodOfPayament;
	
	@ManyToOne
	@JoinColumn(name = "id_customer", referencedColumnName = "idCustomer")
	private Customer customer;
	
	@OneToOne(mappedBy = "invoice")
	private Product product;
	
	@ManyToOne
	@JoinColumn(name = "id_wps", referencedColumnName = "idWps")
	private WorkProgressStatuts wps;
	
	@ManyToOne
	@JoinColumn(name = "id_approve", referencedColumnName = "approveId")
	private Approve approve;
}
