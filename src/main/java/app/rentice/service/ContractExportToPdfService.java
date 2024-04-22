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
    public void writeTableData(Document document, List<Contract> data) {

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

        }

    }


    public void exportToPDFByCustomer(HttpServletResponse response, List<Contract> data, String customer) throws IOException {

        // init respose
        response = initResponseForExportPdf(response, "Report_Contracts_Customer_" + customer);

        // define paper size
        Document document = new Document(PageSize.A4);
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

        writeTableData(document, data);

        document.close();
    }


}
