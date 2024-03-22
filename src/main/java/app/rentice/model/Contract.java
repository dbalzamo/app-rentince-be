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

	@Column(name = "business_name", nullable = false)
	public Long contrattoPadre;

	@Column(name = "lotto", nullable = false)
	public String lotto;

	@Column(name = "area", nullable = false)
	public String area;

	@Column(name = "contrattoFirmato", nullable = false)
	public String contrattoFirmato;

	@Column(name = "oggettoContrattoEsecutivo", nullable = false)
	public String oggettoContrattoEsecutivo;

	@Column(name = "contrattoQuadro", nullable = false)
	public boolean contrattoQuadro ;

	@Column(name = "trattamentoDatiPersonali", nullable = false)
	public boolean trattamentoDatiPersonali;

	@Column(name = "nominaFornitoreResponsabileTrattamento", nullable = false)
	public String nominaFornitoreResponsabileTrattamento;

	@Column(name = "nOrdine", nullable = false)
	public Long nOrdine;

	@Column(name = "dataOrdine", nullable = false)
	public String dataOrdine;

	@Column(name = "rifContratto", nullable = false)
	public String rifContratto;

	@Column(name = "dataStipulazione", nullable = false)
	public String dataStipulazione;

	@Column(name = "durataMesi", nullable = false)
	public int durataMesi;

	@Column(name = "dataDecorrenza", nullable = false)
	public String dataDecorrenza;

	@Column(name = "dataFine", nullable = false)
	public String dataFine;

	@Column(name = "importoContratto", nullable = false)
	public int importoContratto;

	@Column(name = "quotaADT", nullable = false)
	public int quotaADT;

	@Column(name = "cig", nullable = false)
	public String cig;

	@Column(name = "ricorsoSubappalto", nullable = false)
	public boolean ricorsoSubappalto;

	@Column(name = "terminiDiPagamento", nullable = false)
	public String terminiDiPagamento;

	@Column(name = "motivazioneCedibilita", nullable = false)
	public String motivazioneCedibilita;

	@Column(name = "quote", nullable = false)
	public String quote;

	@Column(name = "WBECodiceCommessa", nullable = false)
	public String WBECodiceCommessa;

	@Column(name = "CRO", nullable = false)
	public String CRO;

	@ManyToOne
	@JoinColumn(name = "id_customer", referencedColumnName = "idCustomer")
	@JsonIgnore
	private Customer customer;
	
	@OneToMany(mappedBy = "contract")
	@JsonIgnore
	private List<Invoice> invoicesList;
	
	
}
