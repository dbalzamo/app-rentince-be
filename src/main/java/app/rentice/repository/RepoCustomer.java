package app.rentice.repository;

import app.rentice.model.Invoice;
import app.rentice.payload.response.InvoiceInfoResponse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import app.rentice.model.Customer;

import java.util.List;


@Repository
public interface RepoCustomer extends JpaRepository<Customer, Long>
{
    Customer findByIdCustomer(Long idCustomer);

    //@Query(nativeQuery = true, value = "SELECT * from customers WHERE MATCH (vat_number, address, pec, business_name, site) AGAINST ( :keyword IN BOOLEAN MODE)")
    @Query(nativeQuery = true, value = "SELECT * from customers WHERE " +
            "abbreviazione_ente LIKE :keyword OR " +
            "accountadt LIKE :keyword OR " +
            "account_roma LIKE :keyword OR " +
            "direttore_commerciale LIKE :keyword OR " +
            "governanceadt LIKE :keyword OR " +
            "indirizzo_ufficio LIKE :keyword OR "+
            "lotto_ente LIKE :keyword OR " +
            "nome_ente LIKE :keyword OR " +
            "nome_ufficio LIKE :keyword OR " +
            "pec_amministrazione LIKE :keyword OR " +
            "pec_ufficio LIKE :keyword OR " +
            "rif_cliente LIKE :keyword OR " +
            "rif_mandataria LIKE :keyword OR " +
            "strumento_ente LIKE :keyword OR " +
            "tipo_ente LIKE :keyword"
    )
    List<Customer> searchCustomers(@Param("keyword") String keyword);
}