package app.rentice.service;

import app.rentice.model.Invoice;
import app.rentice.service.ReportAbstractService;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Row;
import org.springframework.stereotype.Service;
import java.io.IOException;
import java.util.List;

@Service
public class InvoiceExportToExcelService extends ReportAbstractService {

    public void writeTableData(List<Invoice> data) {
        // data
        // font style content
        CellStyle style = getFontContentExcel();

        // starting write on row
        int rowCount= 2;

        // write content
        for (Invoice record : data) {
            Row row = sheet.createRow(rowCount++);
            int columnCount = 0;
            createCell(row, columnCount++, record.getIdInvoice(), style);
            createCell(row, columnCount++, record.getInvoiceName(), style);
            createCell(row, columnCount++, record.getDateOfIssue(), style);
            createCell(row, columnCount++, record.getVatNumber(), style);
            createCell(row, columnCount++, record.getDescription(), style);
            createCell(row, columnCount++, record.getNote(), style);
            createCell(row, columnCount++, record.getTaxable(), style);
            createCell(row, columnCount++, record.getVatTax(), style);
            createCell(row, columnCount++, record.getTotalInvoice(), style);
            createCell(row, columnCount++, record.getMethodOfPayment(), style);
        }
    }


    public void exportToExcel(HttpServletResponse response, List<Invoice> data) throws IOException {
        newReportExcel();

        // response  writer to excel
        response = initResponseForExportExcel(response, "Report Invoice");
        ServletOutputStream outputStream = response.getOutputStream();


        // write sheet, title & header
        String[] headers = new String[]{"ID","NOME","DATE","VAT","DESCRIPTION","NOTE","TAXABLE", "VAT TAX","TOTAL", "PAYMENT"};
        writeTableHeaderExcel("Sheet Invoice", "Report Invoice", headers);

        // write content row
        writeTableData(data);

        workbook.write(outputStream);
        workbook.close();
        outputStream.close();
    }
}