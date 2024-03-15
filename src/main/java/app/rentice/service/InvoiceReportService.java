package app.rentice.service;

import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public interface InvoiceReportService {
    public void exportToPdf(HttpServletResponse response) throws IOException;

    public void exportToExcel(HttpServletResponse response) throws IOException;


}
