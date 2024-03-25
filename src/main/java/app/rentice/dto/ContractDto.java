package app.rentice.dto;

import app.rentice.model.Customer;
import app.rentice.model.Invoice;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
public class ContractDto
{

    private Long idContract;

    private Long contrattoPadre;

    private String lotto;

    private String area;

    private String contrattoFirmato;

    private String oggettoContrattoEsecutivo;

    private boolean contrattoQuadro ;

    private boolean trattamentoDatiPersonali;

    private String nominaFornitoreResponsabileTrattamento;

    private Long nOrdine;

    private String dataOrdine;

    private String rifContratto;

    private String dataStipulazione;

    private int durataMesi;

    private String dataDecorrenza;

    private String dataFine;

    private int importoContratto;

    private int quotaADT;

    private String cig;

    private boolean ricorsoSubappalto;

    private String terminiDiPagamento;

    private String motivazioneCedibilita;

    private String quote;

    private String WBECodiceCommessa;

    private String CRO;

    private Long idCustomer;
}
