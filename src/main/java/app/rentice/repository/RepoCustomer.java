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
    @Query(nativeQuery = true, value = "SELECT * from customers WHERE vat_number LIKE :keyword OR site LIKE :keyword OR address LIKE :keyword OR pec LIKE :keyword OR business_name LIKE :keyword")
    List<Customer> searchCustomers(@Param("keyword") String keyword);
}