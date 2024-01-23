package com.test.security.demo.model;

import java.util.List;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "approves")
@Getter
@Setter
public class Approve {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long approveId;
	
	@Column(name = "business_name")
	private String businessName;
	
	@Column(name = "partita_iva")
	@Size(max = 11)
	private Integer vatNumber;

	@Column(name = "site")
	private String site;
	
	@Column(name = "email")
	@Email
	private String email;
	
	@OneToOne
	@JoinColumn(name = "id_wps", referencedColumnName = "idWps")
	private WorkProgressStatuts wps;
	
	@OneToMany(mappedBy = "approve")
	private List<Invoice> invoices;
}