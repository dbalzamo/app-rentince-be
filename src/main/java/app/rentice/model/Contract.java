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
public class Contract
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long idContract;

	@Column(name = "lotto", nullable = false)
	public String lotto;

	@Column(name = "area", nullable = false)
	public String area;

	@Column(name = "contratto_firmato", nullable = false)
	public String contrattoFirmato;

	@Column(name = "oggetto_contratto_esecutivo", nullable = false)
	public String oggettoContrattoEsecutivo;

	@Column(name = "contratto_quadro", nullable = false)
	public boolean contrattoQuadro ;

	@Column(name = "trattamento_dati_personali", nullable = false)
	public boolean trattamentoDatiPersonali;

	@Column(name = "nomina_fornitore_responsabile_trattamento", nullable = false)
	public String nominaFornitoreResponsabileTrattamento;

	@Column(name = "n_ordine", nullable = false)
	public Long nOrdine;

	@Column(name = "data_ordine", nullable = false)
	public String dataOrdine;

	@Column(name = "rif_contratto", nullable = false)
	public String rifContratto;

	@Column(name = "data_stipulazione", nullable = false)
	public String dataStipulazione;

	@Column(name = "durata_mesi", nullable = false)
	public int durataMesi;

	@Column(name = "data_decorrenza", nullable = false)
	public String dataDecorrenza;

	@Column(name = "data_fine", nullable = false)
	public String dataFine;

	@Column(name = "importo_contratto", nullable = false)
	public int importoContratto;

	@Column(name = "quotaADT", nullable = false)
	public int quotaADT;

	@Column(name = "cig", nullable = false)
	public String cig;

	@Column(name = "ricorso_subappalto", nullable = false)
	public boolean ricorsoSubappalto;

	@Column(name = "termini_di_pagamento", nullable = false)
	public String terminiDiPagamento;

	@Column(name = "motivazione_cedibilita", nullable = false)
	public String motivazioneCedibilita;

	@Column(name = "quote", nullable = false)
	public String quote;

	@Column(name = "wbecodice_commessa", nullable = false)
	public String wbeCodiceCommessa;

	@Column(name = "cro")
	public String cro;

	@ManyToOne
	@JoinColumn(name = "id_customer")
	private Customer customer;
	
	@OneToMany(mappedBy = "contract")
	@JsonIgnore
	private List<Invoice> invoicesList;
	
	
}
