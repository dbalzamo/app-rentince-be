package app.rentice.service;

import app.rentice.model.Contract;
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
public class ContractExportToExcelService extends ReportAbstractService{
    public void writeTableData(List<Contract> data) {
        // data
        // font style content
        CellStyle style = getFontContentExcel();

        // starting write on row
        int rowCount= 2;

        // write content
        for (Contract record : data) {
            Row row = sheet.createRow(rowCount++);
            int columnCount = 0;
            createCell(row, columnCount++, record.getIdContract(), style);
            createCell(row, columnCount++, record.getLotto(), style);
            createCell(row, columnCount++, record.getArea(), style);
            createCell(row, columnCount++, record.getCustomer().getNomeEnte(), style);
            createCell(row, columnCount++, record.getContrattoFirmato(), style);
            createCell(row, columnCount++, record.getOggettoContrattoEsecutivo(), style);
            createCell(row, columnCount++, record.isContrattoQuadro(), style);
            createCell(row, columnCount++, record.isTrattamentoDatiPersonali(), style);
            createCell(row, columnCount++, record.getNominaFornitoreResponsabileTrattamento(), style);
            createCell(row, columnCount++, record.getNOrdine(), style);
            createCell(row, columnCount++, record.getDataOrdine(), style);
            createCell(row, columnCount++, record.getRifContratto(), style);
            createCell(row, columnCount++, record.getDataStipulazione(), style);
            createCell(row, columnCount++, record.getDurataMesi(), style);
            createCell(row, columnCount++, record.getDataDecorrenza(), style);
            createCell(row, columnCount++, record.getDataFine(), style);
            createCell(row, columnCount++, record.getImportoContratto(), style);
            createCell(row, columnCount++, record.getQuotaADT(), style);
            createCell(row, columnCount++, record.getCig(), style);
            createCell(row, columnCount++, record.isRicorsoSubappalto(), style);
            createCell(row, columnCount++, record.getTerminiDiPagamento(), style);
            createCell(row, columnCount++, record.getMotivazioneCedibilita(), style);
            createCell(row, columnCount++, record.getQuote(), style);
            createCell(row, columnCount++, record.getWbeCodiceCommessa(), style);
            createCell(row, columnCount++, record.getCro(), style);
        }
    }


    public void exportToExcel(HttpServletResponse response, List<Contract> data) throws IOException {
        newReportExcel();

        // response  writer to excel
        response = initResponseForExportExcel(response, "Report Invoice");
        ServletOutputStream outputStream = response.getOutputStream();

        // write sheet, title & header
        String[] headers = new String[]{"ID","Lotto","Area","Cliente","Contratto firmato","Oggetto contratto esecutivo","Contratto quadro", "Trattamento dei dati personali",	"Nomina fornitore responsabile",	"Numero ordine"	,"Data ordine",	"Riferimento contratto"	,"Data stipulazione","Durata mesi", "Data decorrenza","Data fine","Importo contratto","Quota ADT", "CIG","Ricorso subappalto","Termini di pagamento","Motivazione cedibilità","Quote",	"WBE Codice Commessa","CRO"	};
        writeTableHeaderExcel( "Report Contracts", headers);

        // write content row
        this.writeTableData(data);
        workbook.write(outputStream);
        workbook.close();
        outputStream.close();
    }
    public void exportToExcelByCustomer(HttpServletResponse response, List<Contract> data) throws IOException {
        newReportExcel();
        newSheetExcel("REPORT CONTRACTS");
        // response  writer to excel
        response = initResponseForExportExcel(response, "Report_Contracts_Customer_" +data.get(0).getCustomer().getNomeEnte());
        ServletOutputStream outputStream = response.getOutputStream();

        // write sheet, title & header
        String[] headers = new String[]{"ID","Lotto","Area","Cliente","Contratto firmato","Oggetto contratto esecutivo","Contratto quadro", "Trattamento dei dati personali",	"Nomina fornitore responsabile",	"Numero ordine"	,"Data ordine",	"Riferimento contratto"	,"Data stipulazione","Durata mesi", "Data decorrenza","Data fine","Importo contratto","Quota ADT", "CIG","Ricorso subappalto","Termini di pagamento","Motivazione cedibilità","Quote",	"WBE Codice Commessa","CRO"	};
        writeTableHeaderExcel( "Report Contracts", headers);

        //write info contract & customer
        org.apache.poi.ss.usermodel.Row row = this.sheet.getRow(0);
        CellStyle styleTitle = workbook.createCellStyle();
        XSSFFont title = workbook.createFont();
        title.setBold(true);
        title.setFontHeight(20);
        styleTitle.setFont(title);

        CellStyle styleValue = workbook.createCellStyle();
        XSSFFont value = workbook.createFont();;
        value.setFontHeight(20);
        styleValue.setFont(value);

        createCell(row, headers.length ,"Cliente:", styleTitle);
        createCell(row, headers.length +1, data.get(0).getCustomer().getNomeEnte(), styleValue);

        // write content row
        writeTableData(data);

        workbook.write(outputStream);
        workbook.close();
        outputStream.close();
    }

}
