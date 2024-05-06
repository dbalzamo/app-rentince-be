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
	//Strumento
	@Column(name = "tipoEnte", nullable = true)
	private String tipoEnte;

	@Column(name = "strumentoEnte", nullable = true)
	private String strumento;

	@Column(name = "lottoEnte", nullable = true)
	private String lotto;

	//Cliente
	@Column(name = "nomeEnte", nullable = false)
	private String nomeEnte;

	@Column(name = "abbreviazioneEnte", nullable = true)
	private String abbreviazioneEnte;

	@Column(name = "nomeUfficio", nullable = true)
	private String nomeUfficio;

	@Column(name = "indirizzoUfficio", nullable = true)
	private String indirizzoUfficio;

	@Column(name = "pecAmministrazione", nullable = true)
	private String pecAmministrazione;

	@Column(name = "pecUfficio", nullable = true)
	private String pecUfficio;
	//Riferimenti
	@Column(name = "governanceADT", nullable = true)
	private String governanceADT;

	@Column(name = "accountADT", nullable = true)
	private String accountADT ;

	@Column(name = "accountRoma", nullable = true)
	private String accountRoma;

	@Column(name = "direttoreCommerciale", nullable = true)
	private String direttoreCommerciale;

	@Column(name = "rifMandataria", nullable = true)
	private String rifMandataria;

	@Column(name = "rifCliente", nullable = true)
	private String rifCliente;
	
	@OneToMany(mappedBy = "customer")
	@JsonIgnore
	private List<Invoice> invoiceList;

	@OneToMany(mappedBy = "customer")
	@JsonIgnore
	private List<Contract> contractsList;
	
}