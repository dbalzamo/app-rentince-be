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

    @Query(nativeQuery = true, value = "SELECT * from customers WHERE MATCH (vat_number, address, pec, business_name, site) AGAINST ( :keyword IN BOOLEAN MODE)")
    List<Customer> searchCustomers(@Param("keyword") String keyword);
}