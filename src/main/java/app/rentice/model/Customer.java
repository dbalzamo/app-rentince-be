package app.rentice.model;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "custmoers")
@Getter
@Setter
public class Customer 
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long idCustomer;
	
	@Column(name = "business_name", nullable = false)
	private String businessName;
	
	@Column(name = "vat_number", nullable = false)
	@Size(max = 11)
	private Integer vatNumber;

	@Column(name = "site", nullable = true)
	private String site;
	
	@Column(name = "email", nullable = false)
	@Email
	private String email;
	
	@OneToMany(mappedBy = "customer")
	private List<Invoice> invoiceList;
	
	
	
	
	
	
	
	
	
	
	@OneToMany(mappedBy = "customer")
	private List<Contract> contractsList;
	
}
