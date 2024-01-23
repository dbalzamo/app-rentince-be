package com.test.security.demo.model;

import jakarta.persistence.*;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "wps_steps")
public class WpsStep {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;

	@Column(name = "description", nullable = false)
	private String description; 
	
	@ManyToOne
	@JoinColumn(name ="id_wps", referencedColumnName = "id_wps")
	private WorkProgressStatuts wps;
}