package app.rentice.dto;

import app.rentice.model.Invoice;
import app.rentice.model.WorkProgressStatuts;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.List;

@Data
public class ApproveDto
{

    private Long approveId;

    private String businessName;

    private String vatNumber;


    private String site;

    private String email;

    private WorkProgressStatuts wps;

    private List<Invoice> invoices;
}
