package app.rentice.dto;

import app.rentice.model.Customer;
import app.rentice.model.Invoice;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
public class ContractDto
{

    private Long idContract;


    private Long raceIdentificationCode;

    private Date stipulationDate;

    private Integer contract_duration;

    private Integer economicConsideration;

    private Customer customer;

    private List<Invoice> invoicesList;
}
