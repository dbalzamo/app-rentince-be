package com.test.security.demo.model;

import java.util.List;

import jakarta.persistence.*;

@Entity
@Table(name = "work_progress_status")
public class WorkProgressStatuts
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer idWps;	
	
	@OneToMany(mappedBy = "wps")
	private List<Invoice> invoiceList;
	
	@OneToOne(mappedBy = "wps")
	private Approve approve;
	

	
	@OneToMany(mappedBy = "wps")
	private List<WpsStep> steps;
}
