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

	@Column(name = "contratto_firmato", nullable = true)
	public String contrattoFirmato;

	@Column(name = "oggetto_contratto_esecutivo", nullable = true)
	public String oggettoContrattoEsecutivo;

	@Column(name = "contratto_quadro", nullable = true)
	public boolean contrattoQuadro ;

	@Column(name = "trattamento_dati_personali", nullable = true)
	public boolean trattamentoDatiPersonali;

	@Column(name = "nomina_fornitore_responsabile_trattamento", nullable = true)
	public String nominaFornitoreResponsabileTrattamento;

	@Column(name = "n_ordine", nullable = true)
	public Long nOrdine;

	@Column(name = "data_ordine", nullable = true)
	public String dataOrdine;

	@Column(name = "rif_contratto", nullable = true)
	public String rifContratto;

	@Column(name = "data_stipulazione", nullable = true)
	public String dataStipulazione;

	@Column(name = "durata_mesi", nullable = true)
	public int durataMesi;

	@Column(name = "data_decorrenza", nullable = true)
	public String dataDecorrenza;

	@Column(name = "data_fine", nullable = true)
	public String dataFine;

	@Column(name = "importo_contratto", nullable = true)
	public int importoContratto;

	@Column(name = "quotaADT", nullable = true)
	public int quotaADT;

	@Column(name = "cig", nullable = true)
	public String cig;

	@Column(name = "ricorso_subappalto", nullable = true)
	public boolean ricorsoSubappalto;

	@Column(name = "termini_di_pagamento", nullable = true)
	public String terminiDiPagamento;

	@Column(name = "motivazione_cedibilita", nullable = true)
	public String motivazioneCedibilita;

	@Column(name = "quote", nullable = true)
	public String quote;

	@Column(name = "wbecodice_commessa", nullable = true)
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
