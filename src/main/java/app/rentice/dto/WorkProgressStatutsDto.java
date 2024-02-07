package app.rentice.dto;

import app.rentice.model.Approve;
import app.rentice.model.Invoice;
import app.rentice.model.WpsStep;

import lombok.Data;

import java.util.List;

@Data
public class WorkProgressStatutsDto
{
    private Integer idWps;

    private List<Invoice> invoiceList;

    private Approve approve;

    private List<WpsStep> steps;
}