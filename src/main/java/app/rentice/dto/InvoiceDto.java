package app.rentice.dto;

import app.rentice.model.*;
import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.Date;

@Data
public class InvoiceDto
{

    private Long idInvoice;


    private Date dateOfIssue;


    private Integer vatNumber;


    private String description;


    private String note;


    private String invoiceName;


    private Double taxable;


    private Double vatTax;


    private Double totalInvoice;


    private String methodOfPayment;


    private Customer customer;


    private Product product;


    private WorkProgressStatuts wps;


    private Approve approve;


    private Contract contract;
}
