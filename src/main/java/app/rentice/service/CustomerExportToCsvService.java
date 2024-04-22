package app.rentice.service;

import app.rentice.model.Contract;
import app.rentice.model.Customer;
import app.rentice.repository.RepoCustomer;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVPrinter;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;

@Service
public class CustomerExportToCsvService {

    private final RepoCustomer customerRepo;


    public CustomerExportToCsvService(RepoCustomer customerRepo){
        this.customerRepo = customerRepo;

    }

    public void writeCustomersToCsv(Writer writer, List<Customer> data){

        try (CSVPrinter csvPrinter = new CSVPrinter(writer, CSVFormat.DEFAULT)) {
            csvPrinter.printRecord("Nome ente","Nome ufficio", "Indirizzo ufficio" ,"PEC Amministrazione","PEC Ufficio","Governance ADT", "Account ADT", "Account Roma","Direttore Commerciale", "Riferimento mandataria", "Riferimento cliente","Tipo ente","Strumento","Lotto");
            for (Customer customer : data) {
                csvPrinter.printRecord(
                        customer.getNomeEnte(),
                        customer.getNomeUfficio(),
                        customer.getIndirizzoUfficio(),
                        customer.getPecAmministrazione(),
                        customer.getPecUfficio(),
                        customer.getGovernanceADT(),
                        customer.getAccountADT(),
                        customer.getAccountRoma(),
                        customer.getDirettoreCommerciale(),
                        customer.getRifMandataria(),
                        customer.getRifCliente(),
                        customer.getTipoEnte(),
                        customer.getStrumento(),
                        customer.getLotto()
                );
            }
        } catch (IOException e) {

        }
    }

}
