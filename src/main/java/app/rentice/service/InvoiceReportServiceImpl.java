package app.rentice.service;

import app.rentice.dto.InvoiceDto;
import app.rentice.model.Invoice;
import app.rentice.repository.InvoiceRepository;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.io.IOException;
import java.util.List;

@Service
public class InvoiceReportServiceImpl implements InvoiceReportService{
    @Autowired
    InvoiceExportToPdfService invoiceExportToPdfService;

    @Autowired
    InvoiceExportToExcelService invoiceExportToExcelService;

    @Autowired
    InvoiceRepository invoiceRepo;
    @Override
    public void exportToPdf(HttpServletResponse response) throws IOException {
        // get all user
        List<Invoice> data = invoiceRepo.findAll();
        // export to pdf
        invoiceExportToPdfService.exportToPDF(response, data);
    }

    @Override
    public void exportToExcel(HttpServletResponse response) throws IOException {
        // get all user
        List<Invoice> data = invoiceRepo.findAll();
        // export to pdf
        invoiceExportToExcelService.exportToExcel(response, data);

    }
}
