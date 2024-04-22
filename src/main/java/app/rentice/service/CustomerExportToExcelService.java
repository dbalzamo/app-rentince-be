package app.rentice.service;

import app.rentice.model.Customer;
import app.rentice.model.Invoice;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;

@Service
public class CustomerExportToExcelService extends ReportAbstractService {

    public void writeTableData(List<Customer> data) {
        // data
        // font style content
        CellStyle style = getFontContentExcel();

        // starting write on row
        int rowCount= 2;

        // write content
        for (Customer record : data) {
            Row row = sheet.createRow(rowCount++);
            int columnCount = 0;
            createCell(row, columnCount++, record.getNomeEnte(), style);
            createCell(row, columnCount++, record.getNomeUfficio(), style);
            createCell(row, columnCount++, record.getIndirizzoUfficio(), style);
            createCell(row, columnCount++, record.getPecAmministrazione(), style);
            createCell(row, columnCount++, record.getPecUfficio(), style);
            createCell(row, columnCount++, record.getGovernanceADT(), style);
            createCell(row, columnCount++, record.getAccountADT(), style);
            createCell(row, columnCount++, record.getAccountRoma(), style);
            createCell(row, columnCount++, record.getDirettoreCommerciale(), style);
            createCell(row, columnCount++, record.getRifMandataria(), style);
            createCell(row, columnCount++, record.getRifCliente(), style);
            createCell(row, columnCount++, record.getTipoEnte(), style);
            createCell(row, columnCount++, record.getStrumento(), style);
            createCell(row, columnCount++, record.getLotto(), style);




        }
    }


    public void exportToExcel(HttpServletResponse response, List<Customer> data) throws IOException {
        newReportExcel();
        newSheetExcel("Report Customers");

        // response  writer to excel
        response = initResponseForExportExcel(response, "Report Customers");
        ServletOutputStream outputStream = response.getOutputStream();


        // write sheet, title & header
        String[] headers = new String[]{"Nome ente","Nome ufficio", "Indirizzo ufficio" ,"PEC Amministrazione","PEC Ufficio","Governance ADT", "Account ADT", "Account Roma","Direttore Commerciale", "Riferimento mandataria", "Riferimento cliente","Tipo ente","Strumento","Lotto"};

        writeTableHeaderExcel( "Report Customers", headers);

        // write content row
        writeTableData(data);

        workbook.write(outputStream);
        workbook.close();
        outputStream.close();
    }

}
