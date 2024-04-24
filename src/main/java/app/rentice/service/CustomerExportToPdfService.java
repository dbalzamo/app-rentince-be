package app.rentice.service;

import app.rentice.model.Contract;
import app.rentice.model.Customer;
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
public class CustomerExportToPdfService extends ReportAbstractService {
    public void writeTableData(PdfPTable table, List<Customer> data) {

      /*  for (Customer item : data) {

            Paragraph contract = new Paragraph(new Phrase("Nome ente: ",getFontSubtitle()));
            contract.setAlignment(Paragraph.ALIGN_CENTER);
            contract.add(String.valueOf(item.getNomeEnte()));
            document.add(contract);

            Paragraph area = new Paragraph("Nome ufficio: "+ item.getNomeUfficio());
            contract.setAlignment(Paragraph.ALIGN_LEFT);
            document.add(area);

            Paragraph contrattoFirmato = new Paragraph("Indirizzo ufficio: " + item.getIndirizzoUfficio());
            contract.setAlignment(Paragraph.ALIGN_LEFT);
            document.add(contrattoFirmato);

            Paragraph oggettoContrattoEsecutivo = new Paragraph("PEC Amministrazione: "+ item.getPecAmministrazione());
            contract.setAlignment(Paragraph.ALIGN_LEFT);
            document.add(oggettoContrattoEsecutivo);

            Paragraph contrattoQuadro = new Paragraph("PEC Ufficio: "+ item.getPecUfficio() );
            contract.setAlignment(Paragraph.ALIGN_LEFT);
            document.add(contrattoQuadro);

            Paragraph trattamentoDatiPersonali = new Paragraph("Governance ADT " + item.getGovernanceADT() );
            contract.setAlignment(Paragraph.ALIGN_LEFT);
            document.add(trattamentoDatiPersonali);

            Paragraph nominaFornitoreResponsabileTrattamento = new Paragraph("Account ADT: "+ item.getAccountADT());
            contract.setAlignment(Paragraph.ALIGN_LEFT);
            document.add(nominaFornitoreResponsabileTrattamento);

            Paragraph nOrdine = new Paragraph("Account Roma: " + item.getAccountRoma());
            contract.setAlignment(Paragraph.ALIGN_LEFT);
            document.add(nOrdine);

            Paragraph dataOrdine = new Paragraph("Direttore Commerciale: " + item.getDirettoreCommerciale());
            contract.setAlignment(Paragraph.ALIGN_LEFT);
            document.add(dataOrdine);
            
            Paragraph dataStipulazione = new Paragraph("Riferimento mandataria: " + item.getRifMandataria());
            contract.setAlignment(Paragraph.ALIGN_LEFT);
            document.add(dataStipulazione);

            Paragraph durataMesi = new Paragraph("Riferimento cliente " + item.getRifCliente());
            contract.setAlignment(Paragraph.ALIGN_LEFT);
            document.add(durataMesi);

            Paragraph dataDecorrenza = new Paragraph("Tipo ente: "+ item.getTipoEnte());
            contract.setAlignment(Paragraph.ALIGN_LEFT);
            document.add(dataDecorrenza);

            Paragraph dataFine = new Paragraph("Strumento: "+ item.getStrumento());
            contract.setAlignment(Paragraph.ALIGN_LEFT);
            document.add(dataFine);

            Paragraph importoContratto = new Paragraph("Lotto: "+ item.getLotto());
            contract.setAlignment(Paragraph.ALIGN_LEFT);
            document.add(importoContratto);

        }*/

        table.setWidthPercentage(100);
        // cell
        PdfPCell cell = new PdfPCell();
        for (Customer item : data) {
            cell.setPhrase(new Phrase(String.valueOf(item.getNomeEnte()), getFontContent()));
            table.addCell(cell);
            cell.setPhrase(new Phrase(String.valueOf(item.getNomeUfficio()), getFontContent()));
            table.addCell(cell);
            cell.setPhrase(new Phrase(String.valueOf(item.getIndirizzoUfficio()), getFontContent()));
            table.addCell(cell);
            cell.setPhrase(new Phrase(String.valueOf(item.getPecAmministrazione()), getFontContent()));
            table.addCell(cell);
            cell.setPhrase(new Phrase(String.valueOf(item.getPecUfficio()), getFontContent()));
            table.addCell(cell);
            cell.setPhrase(new Phrase(String.valueOf(item.getGovernanceADT()), getFontContent()));
            table.addCell(cell);
            cell.setPhrase(new Phrase(String.valueOf(item.getAccountADT()), getFontContent()));
            table.addCell(cell);
            cell.setPhrase(new Phrase(String.valueOf(item.getAccountRoma()), getFontContent()));
            table.addCell(cell);
            cell.setPhrase(new Phrase(String.valueOf(item.getDirettoreCommerciale()), getFontContent()));
            table.addCell(cell);
            cell.setPhrase(new Phrase(String.valueOf(item.getRifMandataria()), getFontContent()));
            table.addCell(cell);
            cell.setPhrase(new Phrase(String.valueOf(item.getRifCliente()), getFontContent()));
            table.addCell(cell);
            cell.setPhrase(new Phrase(String.valueOf(item.getTipoEnte()), getFontContent()));
            table.addCell(cell);
            cell.setPhrase(new Phrase(String.valueOf(item.getStrumento()), getFontContent()));
            table.addCell(cell);
            cell.setPhrase(new Phrase(String.valueOf(item.getLotto()), getFontContent()));
            table.addCell(cell);
        }

    }


    public void exportToPDF(HttpServletResponse response, List<Customer> data) throws IOException {

        // init respose
        response = initResponseForExportPdf(response, "Report_Customer");

        // define paper size
        Document document = new Document(PageSize.A4.rotate());
        PdfWriter.getInstance(document, response.getOutputStream());

        // start document
        document.open();

        // title
        Paragraph title = new Paragraph("Report Customers", getFontTitle());

        title.setAlignment(Paragraph.ALIGN_CENTER);
        document.add(title);
        DateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd:hh:mm:ss");
        String currentDateTime = dateFormatter.format(new Date());
        // subtitel
        Paragraph subtitel = new Paragraph("Report Date : "+currentDateTime, getFontSubtitle());
        subtitel.setAlignment(Paragraph.ALIGN_LEFT);
        document.add(subtitel);

        enterSpace(document);
        String[] headers = new String[]{"Nome ente","Nome ufficio", "Indirizzo ufficio" ,"PEC Amministrazione","PEC Ufficio","Governance ADT", "Account ADT", "Account Roma","Direttore Commerciale", "Riferimento mandataria", "Riferimento cliente","Tipo ente","Strumento","Lotto"};
        PdfPTable tableHeader = new PdfPTable(headers.length);
        writeTableHeaderPdf(tableHeader, headers);
        document.add(tableHeader);

        // table content
        PdfPTable tableData = new PdfPTable(headers.length);
        writeTableData(tableData, data);
        document.add(tableData);
        document.close();
    }

}
