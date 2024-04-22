package app.rentice.service;

import app.rentice.model.Invoice;
import com.lowagie.text.Document;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Service;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@Service
public class InvoiceExportToPdfService extends ReportAbstractService  {

    public void writeTableData(PdfPTable table, List<Invoice> data) {

        // for auto wide by paper  size
        table.setWidthPercentage(100);
        // cell
        PdfPCell cell = new PdfPCell();
        for (Invoice item : data) {
            cell.setPhrase(new Phrase(String.valueOf(item.getIdInvoice()), getFontContent()));
            table.addCell(cell);
            cell.setPhrase(new Phrase(String.valueOf(item.getInvoiceName()), getFontContent()));
            table.addCell(cell);
            cell.setPhrase(new Phrase(String.valueOf(item.getDateOfIssue().toString()), getFontContent()));
            table.addCell(cell);
            cell.setPhrase(new Phrase(String.valueOf(item.getVatNumber()), getFontContent()));
            table.addCell(cell);
            cell.setPhrase(new Phrase(String.valueOf(item.getDescription()), getFontContent()));
            table.addCell(cell);
            cell.setPhrase(new Phrase(String.valueOf(item.getNote()), getFontContent()));
            table.addCell(cell);
            cell.setPhrase(new Phrase(String.valueOf(item.getTaxable()), getFontContent()));
            table.addCell(cell);
            cell.setPhrase(new Phrase(String.valueOf(item.getVatTax()), getFontContent()));
            table.addCell(cell);
            cell.setPhrase(new Phrase(String.valueOf(item.getTotalInvoice()), getFontContent()));
            table.addCell(cell);
            cell.setPhrase(new Phrase(String.valueOf(item.getMethodOfPayment()), getFontContent()));
            table.addCell(cell);
        }

    }


    public void exportToPDF(HttpServletResponse response, List<Invoice> data) throws IOException {

        // init respose
        response = initResponseForExportPdf(response, "INVOICE");

        // define paper size
        Document document = new Document(PageSize.A4);
        PdfWriter.getInstance(document, response.getOutputStream());

        // start document
        document.open();

        // title
        Paragraph title = new Paragraph("Report Invoices", getFontTitle());
        title.setAlignment(Paragraph.ALIGN_CENTER);
        document.add(title);
        DateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd:hh:mm:ss");
        String currentDateTime = dateFormatter.format(new Date());
        // subtitel
        Paragraph subtitel = new Paragraph("Report Date : "+currentDateTime, getFontSubtitle());
        subtitel.setAlignment(Paragraph.ALIGN_LEFT);
        document.add(subtitel);

        enterSpace(document);

        // table header
        String[] headers = new String[]{"ID","NOME","DATE","VAT","DESCRIPTION","NOTE","TAXABLE", "VAT TAX","TOTAL", "PAYMENT"};
        PdfPTable tableHeader = new PdfPTable(10);
        writeTableHeaderPdf(tableHeader, headers);
        document.add(tableHeader);

        // table content
        PdfPTable tableData = new PdfPTable(10);
        writeTableData(tableData, data);
        document.add(tableData);

        document.close();
    }

    public void exportToPDFByContract(HttpServletResponse response, List<Invoice> data, String customer, String contract) throws IOException {

        // init respose
        response = initResponseForExportPdf(response, "INVOICE");

        // define paper size
        Document document = new Document(PageSize.A4);
        PdfWriter.getInstance(document, response.getOutputStream());

        // start document
        document.open();

        // title
        Paragraph title = new Paragraph("Report Invoices", getFontTitle());

        title.setAlignment(Paragraph.ALIGN_CENTER);
        document.add(title);
        DateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd:hh:mm:ss");
        String currentDateTime = dateFormatter.format(new Date());
        // subtitel
        Paragraph subtitel = new Paragraph("Report Date : "+currentDateTime, getFontSubtitle());
        subtitel.setAlignment(Paragraph.ALIGN_LEFT);
        document.add(subtitel);

        // info customer & contract
        Paragraph titleCustomer = new Paragraph(new Phrase("Customer: " +customer,getFontSubtitle()));
        Paragraph titleContract = new Paragraph(new Phrase("Contract: " +contract,getFontSubtitle()));
        document.add(titleCustomer);
        document.add(titleContract);


        enterSpace(document);

        // table header
        String[] headers = new String[]{"ID","NOME","DATE","VAT","DESCRIPTION","NOTE","TAXABLE", "VAT TAX","TOTAL", "PAYMENT"};
        PdfPTable tableHeader = new PdfPTable(10);
        writeTableHeaderPdf(tableHeader, headers);
        document.add(tableHeader);

        // table content
        PdfPTable tableData = new PdfPTable(10);
        writeTableData(tableData, data);
        document.add(tableData);

        document.close();
    }


}