package app.rentice.service;

import app.rentice.model.Contract;
import app.rentice.model.Invoice;
import app.rentice.repository.ContractRepository;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVPrinter;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.Writer;
import java.util.List;

@Service
public class ContractExportToCsvService {
    private final ContractRepository contractRepository;

    public ContractExportToCsvService(ContractRepository contractRepository){
        this.contractRepository = contractRepository;
    }

    public void writeContractsToCsvByCustomer(Writer writer, List<Contract> contracts ,Long idCustomer){

        try (CSVPrinter csvPrinter = new CSVPrinter(writer, CSVFormat.DEFAULT)) {
            csvPrinter.printRecord("ID","Lotto","Area","Cliente","Contratto firmato","Oggetto contratto esecutivo","Contratto quadro", "Trattamento dei dati personali","Nomina fornitore responsabile","Numero ordine"	,"Data ordine",	"Riferimento contratto"	,"Data stipulazione","Durata mesi", "Data decorrenza","Data fine","Importo contratto","Quota ADT", "CIG","Ricorso subappalto","Termini di pagamento","Motivazione cedibilità","Quote",	"WBE Codice Commessa","CRO"	);
            for (Contract contract : contracts) {
                csvPrinter.printRecord(
                        contract.getIdContract(),
                        contract.getLotto(),
                        contract.getArea(),
                        contract.getContrattoFirmato(),
                        contract.getOggettoContrattoEsecutivo(),
                        contract.isContrattoQuadro(),
                        contract.isTrattamentoDatiPersonali(),
                        contract.getNominaFornitoreResponsabileTrattamento(),
                        contract.getNOrdine(),
                        contract.getDataOrdine(),
                        contract.getRifContratto(),
                        contract.getDataStipulazione(),
                        contract.getDurataMesi(),
                        contract.getDataDecorrenza(),
                        contract.getDataFine(),
                        contract.getImportoContratto(),
                        contract.getQuotaADT(),
                        contract.getCig(),
                        contract.isRicorsoSubappalto(),
                        contract.getTerminiDiPagamento(),
                        contract.getMotivazioneCedibilita(),
                        contract.getQuote(),
                        contract.getWbeCodiceCommessa(),
                        contract.getCro()
                );
            }
        } catch (IOException e) {

        }
    }


}
