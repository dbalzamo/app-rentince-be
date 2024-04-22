package app.rentice.service;

import app.rentice.model.Invoice;
import app.rentice.repository.InvoiceRepository;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVPrinter;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.Writer;
import java.util.List;

import static java.lang.System.console;
import static java.lang.System.getLogger;

@Service
public class CsvExportService {

    private final InvoiceRepository invoiceRepository;

    public CsvExportService(InvoiceRepository invoiceRepository){

        this.invoiceRepository = invoiceRepository;
    }
    public void writeEmployeesToCsv(Writer writer) {
        List<Invoice> invoices = invoiceRepository.findAll();
        try (CSVPrinter csvPrinter = new CSVPrinter(writer, CSVFormat.DEFAULT)) {
            csvPrinter.printRecord("ID","NOME","DATE","VAT","DESCRIPTION","NOTE","TAXABLE", "VAT TAX","TOTAL", "PAYMENT");
            for (Invoice invoice : invoices) {
                csvPrinter.printRecord(invoice.getIdInvoice(), invoice.getInvoiceName(), invoice.getDateOfIssue().toString(), invoice.getVatNumber(), invoice.getDescription(), invoice.getNote(), invoice.getTaxable(), invoice.getVatTax(), invoice.getTotalInvoice(), invoice.getMethodOfPayment());
            }
        } catch (IOException e) {

        }
    }

    public void writeInvoicesToCsvByContracts(Writer writer,List<Invoice> invoices) {

        try (CSVPrinter csvPrinter = new CSVPrinter(writer, CSVFormat.DEFAULT)) {
            csvPrinter.printRecord("ID","NOME","DATE","VAT","DESCRIPTION","NOTE","TAXABLE", "VAT TAX","TOTAL", "PAYMENT");
            for (Invoice invoice : invoices) {
                csvPrinter.printRecord(invoice.getIdInvoice(), invoice.getInvoiceName(), invoice.getDateOfIssue().toString(), invoice.getVatNumber(), invoice.getDescription(), invoice.getNote(), invoice.getTaxable(), invoice.getVatTax(), invoice.getTotalInvoice(), invoice.getMethodOfPayment());
            }
        } catch (IOException e) {

        }
    }
}