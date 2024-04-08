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
	@Column(name = "tipoEnte", nullable = false)
	private String tipoEnte;

	@Column(name = "strumentoEnte", nullable = false)
	private String strumento;

	@Column(name = "lottoEnte", nullable = false)
	private String lotto;

	//Cliente
	@Column(name = "nomeEnte", nullable = false)
	private String nomeEnte;

	@Column(name = "abbreviazioneEnte", nullable = false)
	private String abbreviazioneEnte;

	@Column(name = "nomeUfficio", nullable = false)
	private String nomeUfficio;

	@Column(name = "indirizzoUfficio", nullable = false)
	private String indirizzoUfficio;

	@Column(name = "pecAmministrazione", nullable = false)
	private String pecAmministrazione;

	@Column(name = "pecUfficio", nullable = false)
	private String pecUfficio;
	//Riferimenti
	@Column(name = "governanceADT", nullable = false)
	private String governanceADT;

	@Column(name = "accountADT", nullable = false)
	private String accountADT ;

	@Column(name = "accountRoma", nullable = false)
	private String accountRoma;

	@Column(name = "direttoreCommerciale", nullable = false)
	private String direttoreCommerciale;

	@Column(name = "rifMandataria", nullable = false)
	private String rifMandataria;

	@Column(name = "rifCliente", nullable = false)
	private String rifCliente;
	
	@OneToMany(mappedBy = "customer")
	@JsonIgnore
	private List<Invoice> invoiceList;

	@OneToMany(mappedBy = "customer")
	@JsonIgnore
	private List<Contract> contractsList;
	
}