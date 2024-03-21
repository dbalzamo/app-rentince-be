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
	public String tipoEnte;

	@Column(name = "strumentoEnte", nullable = false)
	public String strumento;

	@Column(name = "lottoEnte", nullable = false)
	public String lotto;

	//Cliente
	@Column(name = "nomeEnte", nullable = false)
	public String nomeEnte;

	@Column(name = "abbreviazioneEnte", nullable = false)
	public String abbreviazioneEnte;

	@Column(name = "nomeUfficio", nullable = false)
	public String nomeUfficio;

	@Column(name = "indirizzoUfficio", nullable = false)
	public String indirizzoUfficio;

	@Column(name = "pecAmministrazione", nullable = false)
	public String pecAmministrazione;

	@Column(name = "pecUfficio", nullable = false)
	public String pecUfficio;
	//Riferimenti
	@Column(name = "governanceADT", nullable = false)
	public String governanceADT;

	@Column(name = "accountADT", nullable = false)
	public String accountADT ;

	@Column(name = "accountRoma", nullable = false)
	public String accountRoma;

	@Column(name = "direttoreCommerciale", nullable = false)
	public String direttoreCommerciale;

	@Column(name = "rifMandataria", nullable = false)
	public String rifMandataria;

	@Column(name = "rifCliente", nullable = false)
	public String rifCliente;
	
	@OneToMany(mappedBy = "customer")
	@JsonIgnore
	private List<Invoice> invoiceList;

	@OneToMany(mappedBy = "customer")
	@JsonIgnore
	private List<Contract> contractsList;
	
}