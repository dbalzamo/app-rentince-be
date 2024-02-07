package app.rentice.dto;

import app.rentice.model.Contract;
import app.rentice.model.Invoice;
import lombok.Data;

import java.util.List;

@Data
public class CustomerDto
{
    private Long idCustomer;

    private String businessName;

    private String vatNumber;

    private String site;

    private String pec;

    private String address;

    private double sales;

    private List<Invoice> invoiceList;

    private List<Contract> contractsList;
}