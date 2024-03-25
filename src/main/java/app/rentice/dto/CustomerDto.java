package app.rentice.dto;

import app.rentice.model.Contract;
import app.rentice.model.Invoice;
import jakarta.persistence.Column;
import lombok.Data;

import java.util.List;

@Data
public class CustomerDto
{
    private Long idCustomer;

    private String tipoEnte;

    private String strumento;

    private String lotto;

    private String nomeEnte;

    private String abbreviazioneEnte;

    private String nomeUfficio;

    private String indirizzoUfficio;

    private String pecAmministrazione;

    private String pecUfficio;

    private String governanceADT;

    private String accountADT;

    private String accountRoma;

    private String direttoreCommerciale;

    private String rifMandataria;

    private String rifCliente;

}