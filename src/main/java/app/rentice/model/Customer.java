package app.rentice.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import jakarta.validation.constraints.*;
import lombok.Data;

import org.springframework.stereotype.Indexed;


@Entity
@Table(name = "customers")
@Data
public class Customer 
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long idCustomer;


	@Column(name = "business_name", nullable = false)
	private String businessName;


	@Column(name = "vat_number", nullable = false, unique = true)
	@Size(max = 11)
	private String vatNumber;


	@Column(name = "site", nullable = true)
	private String site;


	@Column(name = "pec", nullable = false)
	@NotBlank(message = "PEC cannot be empty")
	@Email(message = "PEC must be a valid email address")
	private String pec;


	@Column(name = "address", nullable = false)
	@NotBlank(message = "The address cannot be blank")
	private String address;
	
	@Column(name = "sales", nullable = false)
	private double sales;
	
	@OneToMany(mappedBy = "customer")
	@JsonIgnore
	private List<Invoice> invoiceList;

	@OneToMany(mappedBy = "customer")
	@JsonIgnore
	private List<Contract> contractsList;
	
}