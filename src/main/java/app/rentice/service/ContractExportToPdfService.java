package app.rentice.service;

import app.rentice.model.Contract;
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
public class ContractExportToPdfService extends ReportAbstractService{
    public void writeTableData(PdfPTable table, List<Contract> data) {
/*
        for (Contract item : data) {

            Paragraph contract = new Paragraph(new Phrase("ID Contratto: ",getFontSubtitle()));
            contract.setAlignment(Paragraph.ALIGN_CENTER);
            contract.add(String.valueOf(item.getIdContract()));
            document.add(contract);

            Paragraph area = new Paragraph("Area: "+ item.getArea());
            contract.setAlignment(Paragraph.ALIGN_LEFT);
            document.add(area);

            Paragraph contrattoFirmato = new Paragraph("Contratto Firmato: "+ item.getContrattoFirmato());
            contract.setAlignment(Paragraph.ALIGN_LEFT);
            document.add(contrattoFirmato);

            Paragraph oggettoContrattoEsecutivo = new Paragraph("Oggetto contratto esecutivo "+ item.getOggettoContrattoEsecutivo());
            contract.setAlignment(Paragraph.ALIGN_LEFT);
            document.add(oggettoContrattoEsecutivo);

            Paragraph contrattoQuadro = new Paragraph("Contratto quadro: "+ (item.isContrattoQuadro() ? "SI" :"NO"));
            contract.setAlignment(Paragraph.ALIGN_LEFT);
            document.add(contrattoQuadro);

            Paragraph trattamentoDatiPersonali = new Paragraph("Trattamento dati personali: "+ (item.isTrattamentoDatiPersonali() ? "SI" : "NO"));
            contract.setAlignment(Paragraph.ALIGN_LEFT);
            document.add(trattamentoDatiPersonali);

            Paragraph nominaFornitoreResponsabileTrattamento = new Paragraph("Nomina fornitore responsabile trattamento: "+ item.getNominaFornitoreResponsabileTrattamento());
            contract.setAlignment(Paragraph.ALIGN_LEFT);
            document.add(nominaFornitoreResponsabileTrattamento);

            Paragraph nOrdine = new Paragraph("N ordine: "+ item.getNOrdine());
            contract.setAlignment(Paragraph.ALIGN_LEFT);
            document.add(nOrdine);

            Paragraph dataOrdine = new Paragraph("Data Ordine: "+ item.getDataOrdine());
            contract.setAlignment(Paragraph.ALIGN_LEFT);
            document.add(dataOrdine);

            Paragraph rifContratto = new Paragraph("Riferimento contratto: "+ item.getRifContratto());
            contract.setAlignment(Paragraph.ALIGN_LEFT);
            document.add(rifContratto);

            Paragraph dataStipulazione = new Paragraph("Data stipulazione: "+ item.getDataStipulazione());
            contract.setAlignment(Paragraph.ALIGN_LEFT);
            document.add(dataStipulazione);

            Paragraph durataMesi = new Paragraph("Durata mesi: "+ item.getDurataMesi());
            contract.setAlignment(Paragraph.ALIGN_LEFT);
            document.add(durataMesi);

            Paragraph dataDecorrenza = new Paragraph("Data decorrenza: "+ item.getDataDecorrenza());
            contract.setAlignment(Paragraph.ALIGN_LEFT);
            document.add(dataDecorrenza);

            Paragraph dataFine = new Paragraph("Data fine: "+ item.getDataFine());
            contract.setAlignment(Paragraph.ALIGN_LEFT);
            document.add(dataFine);

            Paragraph importoContratto = new Paragraph("Importo contratto: "+ item.getImportoContratto());
            contract.setAlignment(Paragraph.ALIGN_LEFT);
            document.add(importoContratto);

            Paragraph quotaADT = new Paragraph("Quota ADT: "+ item.getQuotaADT());
            contract.setAlignment(Paragraph.ALIGN_LEFT);
            document.add(quotaADT);

            Paragraph cig = new Paragraph("Cig: "+ item.getCig());
            contract.setAlignment(Paragraph.ALIGN_LEFT);
            document.add(cig);

            Paragraph ricorsoSubappalto = new Paragraph("Ricorso subapparto: "+ (item.isRicorsoSubappalto()?"SI" : "NO"));
            contract.setAlignment(Paragraph.ALIGN_LEFT);
            document.add(ricorsoSubappalto);

            Paragraph terminiDiPagamento = new Paragraph("Termini di pagamento: "+ item.getTerminiDiPagamento());
            contract.setAlignment(Paragraph.ALIGN_LEFT);
            document.add(terminiDiPagamento);

            Paragraph motivazioneCedibilita = new Paragraph("Motivazione cedibilità: "+ item.getMotivazioneCedibilita());
            contract.setAlignment(Paragraph.ALIGN_LEFT);
            document.add(motivazioneCedibilita);

            Paragraph quote = new Paragraph("Quote: "+ item.getQuote());
            contract.setAlignment(Paragraph.ALIGN_LEFT);
            document.add(quote);

            Paragraph wbeCodiceCommessa = new Paragraph("WBE codice commessa: "+ item.getWbeCodiceCommessa());
            contract.setAlignment(Paragraph.ALIGN_LEFT);
            document.add(wbeCodiceCommessa);

            Paragraph cro = new Paragraph("CRO: "+ item.getCro());
            contract.setAlignment(Paragraph.ALIGN_LEFT);
            document.add(cro);

        }*/

        table.setWidthPercentage(100);
        // cell
        PdfPCell cell = new PdfPCell();
        for (Contract item : data) {
            cell.setPhrase(new Phrase(String.valueOf(item.getIdContract()), getFontContent()));
            table.addCell(cell);
            cell.setPhrase(new Phrase(String.valueOf(item.getLotto()), getFontContent()));
            table.addCell(cell);
            cell.setPhrase(new Phrase(String.valueOf(item.getArea()), getFontContent()));
            table.addCell(cell);
            cell.setPhrase(new Phrase(String.valueOf(item.getCustomer().getNomeEnte()), getFontContent()));
            table.addCell(cell);
            cell.setPhrase(new Phrase(String.valueOf(item.getContrattoFirmato()), getFontContent()));
            table.addCell(cell);
            cell.setPhrase(new Phrase(String.valueOf(item.getOggettoContrattoEsecutivo()), getFontContent()));
            table.addCell(cell);
            cell.setPhrase(new Phrase(String.valueOf(item.isContrattoQuadro() ? "SI" :"NO"), getFontContent()));
            table.addCell(cell);
            cell.setPhrase(new Phrase(String.valueOf(item.isTrattamentoDatiPersonali() ? "SI" : "NO"), getFontContent()));
            table.addCell(cell);
            cell.setPhrase(new Phrase(String.valueOf(item.getNominaFornitoreResponsabileTrattamento()), getFontContent()));
            table.addCell(cell);
            cell.setPhrase(new Phrase(String.valueOf(item.getNOrdine()), getFontContent()));
            table.addCell(cell);
            cell.setPhrase(new Phrase(String.valueOf(item.getDataOrdine()), getFontContent()));
            table.addCell(cell);
            cell.setPhrase(new Phrase(String.valueOf(item.getRifContratto()), getFontContent()));
            table.addCell(cell);
            cell.setPhrase(new Phrase(String.valueOf(item.getDataStipulazione()), getFontContent()));
            table.addCell(cell);
            cell.setPhrase(new Phrase(String.valueOf(item.getDurataMesi()), getFontContent()));
            table.addCell(cell);
            cell.setPhrase(new Phrase(String.valueOf(item.getDataDecorrenza()), getFontContent()));
            table.addCell(cell);
            cell.setPhrase(new Phrase(String.valueOf(item.getDataFine()), getFontContent()));
            table.addCell(cell);
            cell.setPhrase(new Phrase(String.valueOf(item.getImportoContratto()), getFontContent()));
            table.addCell(cell);
            cell.setPhrase(new Phrase(String.valueOf(item.getQuotaADT()), getFontContent()));
            table.addCell(cell);
            cell.setPhrase(new Phrase(String.valueOf(item.getCig()), getFontContent()));
            table.addCell(cell);
            cell.setPhrase(new Phrase(String.valueOf(item.isRicorsoSubappalto()), getFontContent()));
            table.addCell(cell);
            cell.setPhrase(new Phrase(String.valueOf(item.getTerminiDiPagamento()), getFontContent()));
            table.addCell(cell);
            cell.setPhrase(new Phrase(String.valueOf(item.getMotivazioneCedibilita()), getFontContent()));
            table.addCell(cell);
            cell.setPhrase(new Phrase(String.valueOf(item.getQuote()), getFontContent()));
            table.addCell(cell);
            cell.setPhrase(new Phrase(String.valueOf(item.getWbeCodiceCommessa()), getFontContent()));
            table.addCell(cell);
            cell.setPhrase(new Phrase(String.valueOf(item.getCro()), getFontContent()));
            table.addCell(cell);
        }
    }


    public void exportToPDFByCustomer(HttpServletResponse response, List<Contract> data, String customer) throws IOException {

        // init respose
        response = initResponseForExportPdf(response, "Report_Contracts_Customer_" + customer);

        // define paper size
        Document document = new Document(PageSize.A4.rotate());
        PdfWriter.getInstance(document, response.getOutputStream());

        // start document
        document.open();

        // title
        Paragraph title = new Paragraph("Report Contracts", getFontTitle());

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
        document.add(titleCustomer);
        enterSpace(document);

        String[] headers = new String[]{"ID","Lotto","Area","Cliente","Contratto firmato","Oggetto contratto esecutivo","Contratto quadro", "Trattamento dei dati personali",	"Nomina fornitore responsabile",	"Numero ordine"	,"Data ordine",	"Riferimento contratto"	,"Data stipulazione","Durata mesi", "Data decorrenza","Data fine","Importo contratto","Quota ADT", "CIG","Ricorso subappalto","Termini di pagamento","Motivazione cedibilità","Quote","WBE Codice Commessa","CRO"	};
        PdfPTable tableHeader = new PdfPTable(headers.length);
        writeTableHeaderPdf(tableHeader, headers);
        document.add(tableHeader);

        // table content
        PdfPTable tableData = new PdfPTable(headers.length);
        writeTableData(tableData, data);
        document.add(tableData);

        writeTableData(tableData, data);

        document.close();
    }


}
