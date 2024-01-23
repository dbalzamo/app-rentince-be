package com.test.security.demo.model;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "work_progress_status")
public class WorkProgressStatuts
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id_wps;
	
	@OneToMany(mappedBy = "wps")
	private List<Invoice> invoiceList;
	
	@OneToOne(mappedBy = "wps")
	private Approve approve;
}
