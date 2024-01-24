package app.rentice.model;

import java.util.List;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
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
	
	@Column(name = "business_name", nullable = false)
	private String businessName;
	
	@Column(name = "vat_number")
	@Size(max = 11)
	@NotBlank(message = "Vat number cannon't be blank")
	private Integer vatNumber;

	@Column(name = "site", nullable = true)
	private String site;
	
	@Column(name = "email")
	@Email
	@NotBlank(message = "Email cannon't be blank")
	private String email;
	
	@OneToOne
	@JoinColumn(name = "id_wps", referencedColumnName = "idWps")
	private WorkProgressStatuts wps;
	
	@OneToMany(mappedBy = "approve")
	private List<Invoice> invoices;
}