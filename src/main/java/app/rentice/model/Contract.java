package app.rentice.model;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;


@Entity
@Table(name= "contracts")
@Data
public class Contract implements Serializable 
{
	
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long idContract;
	
	@Column(name = "raceIdentificationCode", unique = true)
	private Long raceIdentificationCode;
	
	@Column(name = "stipulation_date")
	@Temporal(TemporalType.DATE)
	@NotBlank(message = "Stipulation date cannon't be blank")
	private Date stipulationDate;
	
	@Column(name = "contract_duration")
	@NotBlank(message = "Contract duration cannon't be blank")
	private Integer contract_duration;
	
	@Column(name = "economic_consideration")
	@NotBlank(message = "Economic Consideration cannon't be blank")
	private Integer economicConsideration;
	
	@ManyToOne
	@JoinColumn(name = "id_customer", referencedColumnName = "idCustomer")
	@JsonIgnore
	private Customer customer;
	
	@OneToMany(mappedBy = "contract")
	@JsonIgnore
	private List<Invoice> invoicesList;
	
	
}
